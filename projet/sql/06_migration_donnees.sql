-- =====================================================================
-- Migration des données de l'ancien modèle (client / boutique / stock)
-- vers le nouveau modèle (catalogue / reseau / commerce).
-- À exécuter APRÈS la génération des schémas par Spring Boot (II-3) ou
-- après 05_modele_cible_manuel.sql. Les identifiants d'origine sont
-- conservés pour garder la traçabilité.
-- =====================================================================
SET FOREIGN_KEY_CHECKS = 0;
SET @v = 0;

-- ---------- catalogue ----------
INSERT INTO catalogue.langue (id, version, date_creation, date_modification, code, nom)
SELECT language_id, @v, last_update, last_update,
       CASE TRIM(name) WHEN 'English' THEN 'en' WHEN 'Italian' THEN 'it' WHEN 'Japanese' THEN 'ja'
                       WHEN 'Mandarin' THEN 'zh' WHEN 'French' THEN 'fr' WHEN 'German' THEN 'de'
                       ELSE CONCAT('x', language_id) END,
       TRIM(name)                                   -- CHAR(20) complété d'espaces dans l'ancien modèle
FROM stock.language;

INSERT INTO catalogue.categorie (id, version, date_creation, date_modification, nom)
SELECT category_id, @v, last_update, last_update, name FROM stock.category;

INSERT INTO catalogue.acteur (id, version, date_creation, date_modification, prenom, nom)
SELECT actor_id, @v, last_update, last_update, first_name, last_name FROM stock.actor;

INSERT INTO catalogue.film (id, version, date_creation, date_modification, titre, description, annee_sortie,
                            duree_minutes, classification, cout_remplacement, langue_id, langue_originale_id)
SELECT film_id, @v, last_update, last_update, title, description, release_year, length,
       REPLACE(rating, '-', '_'),                   -- 'PG-13' -> 'PG_13' (nom de la constante Java)
       replacement_cost, language_id, original_language_id
FROM stock.film;

INSERT INTO catalogue.film_categorie (film_id, categorie_id) SELECT film_id, category_id FROM stock.film_category;
INSERT INTO catalogue.film_acteur (film_id, acteur_id)       SELECT film_id, actor_id    FROM stock.film_actor;

-- La colonne SET devient une vraie table : une ligne par bonus
INSERT INTO catalogue.film_bonus (film_id, bonus)
SELECT film_id, 'BANDE_ANNONCE'  FROM stock.film WHERE FIND_IN_SET('Trailers', special_features)
UNION ALL SELECT film_id, 'COMMENTAIRES'   FROM stock.film WHERE FIND_IN_SET('Commentaries', special_features)
UNION ALL SELECT film_id, 'SCENES_COUPEES' FROM stock.film WHERE FIND_IN_SET('Deleted Scenes', special_features)
UNION ALL SELECT film_id, 'COULISSES'      FROM stock.film WHERE FIND_IN_SET('Behind the Scenes', special_features);

-- ---------- reseau ----------
INSERT INTO reseau.pays (id, version, date_creation, date_modification, nom)
SELECT country_id, @v, last_update, last_update, country FROM client.country;

INSERT INTO reseau.ville (id, version, date_creation, date_modification, nom, pays_id)
SELECT city_id, @v, last_update, last_update, city, country_id FROM client.city;

INSERT INTO reseau.adresse (id, version, date_creation, date_modification, ligne1, ligne2, quartier, code_postal,
                            ville_id, latitude, longitude)
SELECT address_id, @v, last_update, last_update, address, NULLIF(address2, ''), NULLIF(district, ''),
       NULLIF(postal_code, ''), city_id, NULL, NULL
FROM client.address;

INSERT INTO reseau.boutique (id, version, date_creation, date_modification, code, nom, adresse_id, telephone,
                             email, date_ouverture, active)
SELECT s.store_id, @v, s.last_update, s.last_update, CONCAT('B', LPAD(s.store_id, 3, '0')),
       CONCAT('DVD ', c.city), s.address_id, a.phone, NULL, NULL, b'1'
FROM boutique.store s JOIN client.address a ON a.address_id = s.address_id JOIN client.city c ON c.city_id = a.city_id;

-- Les mots de passe (SHA-1 sur 40 caractères) ne sont pas repris : réinitialisation obligatoire
INSERT INTO reseau.employe (id, version, date_creation, date_modification, matricule, prenom, nom, email,
                            telephone, adresse_id, login, mot_de_passe_hash, photo_url, actif)
SELECT st.staff_id, @v, st.last_update, st.last_update, CONCAT('EMP', LPAD(st.staff_id, 4, '0')),
       st.first_name, st.last_name, st.email, a.phone, st.address_id, st.username, NULL, NULL, st.active
FROM boutique.staff st JOIN client.address a ON a.address_id = st.address_id;

-- Rattachement d'origine de chaque employé (vendeur) + désignation des gérants
INSERT INTO reseau.affectation (version, date_creation, date_modification, employe_id, boutique_id, role, date_debut)
SELECT @v, NOW(), NOW(), staff_id, store_id, 'VENDEUR', DATE(last_update) FROM boutique.staff;
INSERT INTO reseau.affectation (version, date_creation, date_modification, employe_id, boutique_id, role, date_debut)
SELECT @v, NOW(), NOW(), manager_staff_id, store_id, 'GERANT', DATE(last_update)
FROM boutique.store WHERE manager_staff_id IS NOT NULL;

-- ---------- commerce ----------
INSERT INTO commerce.client (id, version, date_creation, date_modification, numero_carte, prenom, nom, email,
                             telephone, adresse_id, boutique_inscription_id, date_inscription, actif)
SELECT cu.customer_id, @v, cu.create_date, COALESCE(cu.last_update, cu.create_date),
       CONCAT('C', LPAD(cu.customer_id, 7, '0')), cu.first_name, cu.last_name, cu.email, a.phone,
       cu.address_id, cu.store_id, DATE(cu.create_date), cu.active
FROM client.customer cu JOIN client.address a ON a.address_id = cu.address_id;

INSERT INTO commerce.exemplaire (id, version, date_creation, date_modification, code_barre, film_id, boutique_id,
                                 etat, date_acquisition)
SELECT inventory_id, @v, last_update, last_update, CONCAT('EX', LPAD(inventory_id, 8, '0')), film_id, store_id,
       'BON', DATE(last_update)
FROM stock.inventory;

-- Le tarif unique de l'ancien film devient le tarif initial de chaque boutique qui possède le film
INSERT INTO commerce.tarif (version, date_creation, date_modification, boutique_id, film_id, prix_location,
                            duree_jours, penalite_jour, date_debut, date_fin)
SELECT DISTINCT @v, NOW(), NOW(), i.store_id, f.film_id, f.rental_rate, f.rental_duration, 1.00, '2005-01-01', NULL
FROM stock.inventory i JOIN stock.film f ON f.film_id = i.film_id;

INSERT INTO commerce.location (id, version, date_creation, date_modification, exemplaire_id, client_id, boutique_id,
                               employe_id, date_location, date_retour_prevue, date_retour, prix_applique, statut)
SELECT r.rental_id, @v, r.rental_date, r.last_update, r.inventory_id, r.customer_id, i.store_id, r.staff_id,
       r.rental_date, r.rental_date + INTERVAL f.rental_duration DAY, r.return_date, f.rental_rate,
       CASE WHEN r.return_date IS NOT NULL THEN 'RETOURNEE'
            WHEN r.rental_date + INTERVAL f.rental_duration DAY < NOW() THEN 'EN_RETARD'
            ELSE 'EN_COURS' END
FROM boutique.rental r JOIN stock.inventory i ON i.inventory_id = r.inventory_id
JOIN stock.film f ON f.film_id = i.film_id;

-- La boutique du paiement est celle de la location ; à défaut, celle de l'employé qui a encaissé
INSERT INTO commerce.paiement (id, version, date_creation, date_modification, location_id, client_id, boutique_id,
                               employe_id, montant, date_paiement, mode, type)
SELECT p.payment_id, @v, p.payment_date, COALESCE(p.last_update, p.payment_date), p.rental_id, p.customer_id,
       COALESCE(i.store_id, st.store_id), p.staff_id, p.amount, p.payment_date, 'ESPECES',
       CASE WHEN p.amount > f.rental_rate THEN 'PENALITE_RETARD' ELSE 'LOCATION' END
FROM boutique.payment p
LEFT JOIN boutique.rental r ON r.rental_id = p.rental_id
LEFT JOIN stock.inventory i ON i.inventory_id = r.inventory_id
LEFT JOIN stock.film f ON f.film_id = i.film_id
JOIN boutique.staff st ON st.staff_id = p.staff_id;

SET FOREIGN_KEY_CHECKS = 1;

-- ---------- Contrôles ----------
SELECT 'films'      AS objet, (SELECT COUNT(*) FROM stock.film)          AS ancien, (SELECT COUNT(*) FROM catalogue.film)       AS nouveau
UNION ALL SELECT 'acteurs',     (SELECT COUNT(*) FROM stock.actor),         (SELECT COUNT(*) FROM catalogue.acteur)
UNION ALL SELECT 'clients',     (SELECT COUNT(*) FROM client.customer),     (SELECT COUNT(*) FROM commerce.client)
UNION ALL SELECT 'exemplaires', (SELECT COUNT(*) FROM stock.inventory),     (SELECT COUNT(*) FROM commerce.exemplaire)
UNION ALL SELECT 'locations',   (SELECT COUNT(*) FROM boutique.rental),     (SELECT COUNT(*) FROM commerce.location)
UNION ALL SELECT 'paiements',   (SELECT COUNT(*) FROM boutique.payment),    (SELECT COUNT(*) FROM commerce.paiement)
UNION ALL SELECT 'CA total',    (SELECT SUM(amount) FROM boutique.payment), (SELECT SUM(montant) FROM commerce.paiement);
