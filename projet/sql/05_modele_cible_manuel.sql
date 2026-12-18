-- =====================================================================
-- Modèle cible multi-boutiques : DDL écrit à la main, colonne par colonne,
-- à partir des entités JPA du projet GestionBoutiques.
-- Le DDL officiel est celui que Hibernate génère au démarrage (II-3,
-- fichier target/ddl/create.sql). Ce script sert à :
--   - tester le modèle et la migration sans lancer l'application ;
--   - recréer la base si l'application ne peut pas être lancée.
-- =====================================================================
DROP DATABASE IF EXISTS commerce;
DROP DATABASE IF EXISTS reseau;
DROP DATABASE IF EXISTS catalogue;
CREATE DATABASE catalogue;
CREATE DATABASE reseau;
CREATE DATABASE commerce;

-- ------------------------------ catalogue ------------------------------
CREATE TABLE catalogue.langue (
  id BIGINT NOT NULL AUTO_INCREMENT, version BIGINT NOT NULL,
  date_creation DATETIME(6) NOT NULL, date_modification DATETIME(6) NOT NULL,
  code VARCHAR(5) NOT NULL, nom VARCHAR(40) NOT NULL,
  PRIMARY KEY (id), CONSTRAINT uk_langue_code UNIQUE (code)
) ENGINE=InnoDB;

CREATE TABLE catalogue.categorie (
  id BIGINT NOT NULL AUTO_INCREMENT, version BIGINT NOT NULL,
  date_creation DATETIME(6) NOT NULL, date_modification DATETIME(6) NOT NULL,
  nom VARCHAR(50) NOT NULL,
  PRIMARY KEY (id), CONSTRAINT uk_categorie_nom UNIQUE (nom)
) ENGINE=InnoDB;

CREATE TABLE catalogue.acteur (
  id BIGINT NOT NULL AUTO_INCREMENT, version BIGINT NOT NULL,
  date_creation DATETIME(6) NOT NULL, date_modification DATETIME(6) NOT NULL,
  prenom VARCHAR(60) NOT NULL, nom VARCHAR(60) NOT NULL,
  PRIMARY KEY (id), INDEX idx_acteur_nom (nom)
) ENGINE=InnoDB;

CREATE TABLE catalogue.film (
  id BIGINT NOT NULL AUTO_INCREMENT, version BIGINT NOT NULL,
  date_creation DATETIME(6) NOT NULL, date_modification DATETIME(6) NOT NULL,
  titre VARCHAR(200) NOT NULL, description TEXT, annee_sortie SMALLINT,
  duree_minutes INT, classification VARCHAR(10),
  cout_remplacement DECIMAL(8,2) NOT NULL,
  langue_id BIGINT NOT NULL, langue_originale_id BIGINT,
  PRIMARY KEY (id), INDEX idx_film_titre (titre),
  CONSTRAINT fk_film_langue FOREIGN KEY (langue_id) REFERENCES catalogue.langue (id),
  CONSTRAINT fk_film_langue_originale FOREIGN KEY (langue_originale_id) REFERENCES catalogue.langue (id)
) ENGINE=InnoDB;

CREATE TABLE catalogue.film_categorie (
  film_id BIGINT NOT NULL, categorie_id BIGINT NOT NULL,
  PRIMARY KEY (film_id, categorie_id),
  CONSTRAINT fk_fc_film FOREIGN KEY (film_id) REFERENCES catalogue.film (id),
  CONSTRAINT fk_fc_categorie FOREIGN KEY (categorie_id) REFERENCES catalogue.categorie (id)
) ENGINE=InnoDB;

CREATE TABLE catalogue.film_acteur (
  film_id BIGINT NOT NULL, acteur_id BIGINT NOT NULL,
  PRIMARY KEY (film_id, acteur_id),
  CONSTRAINT fk_fa_film FOREIGN KEY (film_id) REFERENCES catalogue.film (id),
  CONSTRAINT fk_fa_acteur FOREIGN KEY (acteur_id) REFERENCES catalogue.acteur (id)
) ENGINE=InnoDB;

CREATE TABLE catalogue.film_bonus (
  film_id BIGINT NOT NULL, bonus VARCHAR(20) NOT NULL,
  PRIMARY KEY (film_id, bonus),
  CONSTRAINT fk_fb_film FOREIGN KEY (film_id) REFERENCES catalogue.film (id)
) ENGINE=InnoDB;

-- ------------------------------ reseau ------------------------------
CREATE TABLE reseau.pays (
  id BIGINT NOT NULL AUTO_INCREMENT, version BIGINT NOT NULL,
  date_creation DATETIME(6) NOT NULL, date_modification DATETIME(6) NOT NULL,
  code_iso VARCHAR(2), nom VARCHAR(60) NOT NULL,
  PRIMARY KEY (id), CONSTRAINT uk_pays_nom UNIQUE (nom)
) ENGINE=InnoDB;

CREATE TABLE reseau.ville (
  id BIGINT NOT NULL AUTO_INCREMENT, version BIGINT NOT NULL,
  date_creation DATETIME(6) NOT NULL, date_modification DATETIME(6) NOT NULL,
  nom VARCHAR(60) NOT NULL, pays_id BIGINT NOT NULL,
  PRIMARY KEY (id), CONSTRAINT uk_ville_nom_pays UNIQUE (nom, pays_id),
  CONSTRAINT fk_ville_pays FOREIGN KEY (pays_id) REFERENCES reseau.pays (id)
) ENGINE=InnoDB;

CREATE TABLE reseau.adresse (
  id BIGINT NOT NULL AUTO_INCREMENT, version BIGINT NOT NULL,
  date_creation DATETIME(6) NOT NULL, date_modification DATETIME(6) NOT NULL,
  ligne1 VARCHAR(120) NOT NULL, ligne2 VARCHAR(120), quartier VARCHAR(60),
  code_postal VARCHAR(15), ville_id BIGINT NOT NULL,
  latitude DECIMAL(9,6), longitude DECIMAL(9,6),
  PRIMARY KEY (id),
  CONSTRAINT fk_adresse_ville FOREIGN KEY (ville_id) REFERENCES reseau.ville (id)
) ENGINE=InnoDB;

CREATE TABLE reseau.boutique (
  id BIGINT NOT NULL AUTO_INCREMENT, version BIGINT NOT NULL,
  date_creation DATETIME(6) NOT NULL, date_modification DATETIME(6) NOT NULL,
  code VARCHAR(10) NOT NULL, nom VARCHAR(100) NOT NULL, adresse_id BIGINT NOT NULL,
  telephone VARCHAR(25), email VARCHAR(120), date_ouverture DATE, active BIT(1) NOT NULL,
  PRIMARY KEY (id), CONSTRAINT uk_boutique_code UNIQUE (code),
  CONSTRAINT fk_boutique_adresse FOREIGN KEY (adresse_id) REFERENCES reseau.adresse (id)
) ENGINE=InnoDB;

CREATE TABLE reseau.employe (
  id BIGINT NOT NULL AUTO_INCREMENT, version BIGINT NOT NULL,
  date_creation DATETIME(6) NOT NULL, date_modification DATETIME(6) NOT NULL,
  matricule VARCHAR(20) NOT NULL, prenom VARCHAR(60) NOT NULL, nom VARCHAR(60) NOT NULL,
  email VARCHAR(120), telephone VARCHAR(25), adresse_id BIGINT,
  login VARCHAR(50) NOT NULL, mot_de_passe_hash VARCHAR(100), photo_url VARCHAR(255),
  actif BIT(1) NOT NULL,
  PRIMARY KEY (id),
  CONSTRAINT uk_employe_matricule UNIQUE (matricule),
  CONSTRAINT uk_employe_login UNIQUE (login),
  CONSTRAINT uk_employe_email UNIQUE (email),
  CONSTRAINT fk_employe_adresse FOREIGN KEY (adresse_id) REFERENCES reseau.adresse (id)
) ENGINE=InnoDB;

CREATE TABLE reseau.affectation (
  id BIGINT NOT NULL AUTO_INCREMENT, version BIGINT NOT NULL,
  date_creation DATETIME(6) NOT NULL, date_modification DATETIME(6) NOT NULL,
  employe_id BIGINT NOT NULL, boutique_id BIGINT NOT NULL, role VARCHAR(15) NOT NULL,
  date_debut DATE NOT NULL, date_fin DATE,
  PRIMARY KEY (id),
  CONSTRAINT uk_affectation UNIQUE (employe_id, boutique_id, role, date_debut),
  CONSTRAINT fk_affectation_employe FOREIGN KEY (employe_id) REFERENCES reseau.employe (id),
  CONSTRAINT fk_affectation_boutique FOREIGN KEY (boutique_id) REFERENCES reseau.boutique (id)
) ENGINE=InnoDB;

-- ------------------------------ commerce ------------------------------
CREATE TABLE commerce.client (
  id BIGINT NOT NULL AUTO_INCREMENT, version BIGINT NOT NULL,
  date_creation DATETIME(6) NOT NULL, date_modification DATETIME(6) NOT NULL,
  numero_carte VARCHAR(20) NOT NULL, prenom VARCHAR(60) NOT NULL, nom VARCHAR(60) NOT NULL,
  email VARCHAR(120), telephone VARCHAR(25), adresse_id BIGINT,
  boutique_inscription_id BIGINT NOT NULL, date_inscription DATE NOT NULL, actif BIT(1) NOT NULL,
  PRIMARY KEY (id), INDEX idx_client_nom (nom),
  CONSTRAINT uk_client_carte UNIQUE (numero_carte),
  CONSTRAINT uk_client_email UNIQUE (email),
  CONSTRAINT fk_client_adresse FOREIGN KEY (adresse_id) REFERENCES reseau.adresse (id),
  CONSTRAINT fk_client_boutique_inscription FOREIGN KEY (boutique_inscription_id) REFERENCES reseau.boutique (id)
) ENGINE=InnoDB;

CREATE TABLE commerce.exemplaire (
  id BIGINT NOT NULL AUTO_INCREMENT, version BIGINT NOT NULL,
  date_creation DATETIME(6) NOT NULL, date_modification DATETIME(6) NOT NULL,
  code_barre VARCHAR(30) NOT NULL, film_id BIGINT NOT NULL, boutique_id BIGINT NOT NULL,
  etat VARCHAR(15) NOT NULL, date_acquisition DATE,
  PRIMARY KEY (id), CONSTRAINT uk_exemplaire_code_barre UNIQUE (code_barre),
  INDEX idx_exemplaire_boutique_film (boutique_id, film_id),
  CONSTRAINT fk_exemplaire_film FOREIGN KEY (film_id) REFERENCES catalogue.film (id),
  CONSTRAINT fk_exemplaire_boutique FOREIGN KEY (boutique_id) REFERENCES reseau.boutique (id)
) ENGINE=InnoDB;

CREATE TABLE commerce.tarif (
  id BIGINT NOT NULL AUTO_INCREMENT, version BIGINT NOT NULL,
  date_creation DATETIME(6) NOT NULL, date_modification DATETIME(6) NOT NULL,
  boutique_id BIGINT NOT NULL, film_id BIGINT NOT NULL,
  prix_location DECIMAL(8,2) NOT NULL, duree_jours INT NOT NULL, penalite_jour DECIMAL(8,2) NOT NULL,
  date_debut DATE NOT NULL, date_fin DATE,
  PRIMARY KEY (id), CONSTRAINT uk_tarif_boutique_film_debut UNIQUE (boutique_id, film_id, date_debut),
  CONSTRAINT fk_tarif_boutique FOREIGN KEY (boutique_id) REFERENCES reseau.boutique (id),
  CONSTRAINT fk_tarif_film FOREIGN KEY (film_id) REFERENCES catalogue.film (id)
) ENGINE=InnoDB;

CREATE TABLE commerce.location (
  id BIGINT NOT NULL AUTO_INCREMENT, version BIGINT NOT NULL,
  date_creation DATETIME(6) NOT NULL, date_modification DATETIME(6) NOT NULL,
  exemplaire_id BIGINT NOT NULL, client_id BIGINT NOT NULL, boutique_id BIGINT NOT NULL,
  employe_id BIGINT NOT NULL, date_location DATETIME(6) NOT NULL,
  date_retour_prevue DATETIME(6) NOT NULL, date_retour DATETIME(6),
  prix_applique DECIMAL(8,2) NOT NULL, statut VARCHAR(15) NOT NULL,
  PRIMARY KEY (id),
  INDEX idx_location_client (client_id),
  INDEX idx_location_boutique_date (boutique_id, date_location),
  INDEX idx_location_statut (statut),
  CONSTRAINT fk_location_exemplaire FOREIGN KEY (exemplaire_id) REFERENCES commerce.exemplaire (id),
  CONSTRAINT fk_location_client FOREIGN KEY (client_id) REFERENCES commerce.client (id),
  CONSTRAINT fk_location_boutique FOREIGN KEY (boutique_id) REFERENCES reseau.boutique (id),
  CONSTRAINT fk_location_employe FOREIGN KEY (employe_id) REFERENCES reseau.employe (id)
) ENGINE=InnoDB;

CREATE TABLE commerce.paiement (
  id BIGINT NOT NULL AUTO_INCREMENT, version BIGINT NOT NULL,
  date_creation DATETIME(6) NOT NULL, date_modification DATETIME(6) NOT NULL,
  location_id BIGINT, client_id BIGINT NOT NULL, boutique_id BIGINT NOT NULL, employe_id BIGINT NOT NULL,
  montant DECIMAL(10,2) NOT NULL, date_paiement DATETIME(6) NOT NULL,
  mode VARCHAR(20) NOT NULL, type VARCHAR(20) NOT NULL,
  PRIMARY KEY (id),
  INDEX idx_paiement_boutique_date (boutique_id, date_paiement),
  INDEX idx_paiement_client (client_id),
  CONSTRAINT fk_paiement_location FOREIGN KEY (location_id) REFERENCES commerce.location (id),
  CONSTRAINT fk_paiement_client FOREIGN KEY (client_id) REFERENCES commerce.client (id),
  CONSTRAINT fk_paiement_boutique FOREIGN KEY (boutique_id) REFERENCES reseau.boutique (id),
  CONSTRAINT fk_paiement_employe FOREIGN KEY (employe_id) REFERENCES reseau.employe (id)
) ENGINE=InnoDB;
