# Projet JEE / JPA – Boutique de DVD (DIC2 2026/2027, EPT)

## Contenu du dépôt

| Dossier | Contenu | Questions |
|---|---|---|
| `sql/01_schema.sql`, `sql/02_data.sql` | Scripts de sauvegarde fournis | I-1 |
| `sql/03_correctif_routines.sql` | Correction de deux bugs trouvés dans le script d'origine | I-1 |
| `sql/04_insert_film.sql` | Insertion du film *TERANGA EXPRESS* et vérifications | I-2, I-3 |
| `TestJpa/` | Projet Maven JPA standalone (Hibernate 6) : 16 entités + `ListActeur` | I-4, I-5 |
| `GestionBoutiques/` | Projet Spring Boot 3 : nouveau modèle multi-boutiques + API REST pour Angular | II-2, II-3 |
| `sql/05_modele_cible_manuel.sql` | DDL du nouveau modèle écrit à la main (secours / tests) | II-2 |
| `sql/06_migration_donnees.sql` | Migration des données de l'ancien modèle vers le nouveau | II-2 |
| `diagrammes/` | Diagrammes de l'ancien et du nouveau modèle (PNG + PDF) | II-4 |

## Prérequis
MySQL 8, JDK 21, Maven 3.9 (ou IntelliJ IDEA).

## Exécution

```bash
# I-1 : restauration
mysql -u root -p < sql/01_schema.sql
mysql -u root -p < sql/02_data.sql
mysql -u root -p < sql/03_correctif_routines.sql

# I-2 / I-3
mysql -u root -p < sql/04_insert_film.sql

# I-5 : liste des acteurs (adapter user/mot de passe dans persistence.xml)
cd TestJpa && mvn compile exec:java

# II-3 : génération automatique des schémas catalogue / reseau / commerce
cd GestionBoutiques && mvn spring-boot:run
#   -> le DDL généré est écrit dans target/ddl/create.sql

# Reprise des anciennes données dans le nouveau modèle
mysql -u root -p < sql/06_migration_donnees.sql
```

Si le serveur a la journalisation binaire activée et refuse la création des fonctions
(erreur 1419), exécuter d'abord : `SET GLOBAL log_bin_trust_function_creators = 1;`

## API REST (pour le front Angular)
- `GET /api/boutiques` : boutiques actives avec ville, pays et gérant
- `GET /api/boutiques/chiffre-affaires` : chiffre d'affaires par boutique
- `GET /api/boutiques/{id}/films/{filmId}/disponibles` : exemplaires disponibles
- `GET /api/films?titre=...` : recherche de films

CORS ouvert pour `http://localhost:4200`.
