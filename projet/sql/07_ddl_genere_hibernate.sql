
    create database catalogue;

    create database commerce;

    create database reseau;

    create table catalogue.acteur (
        date_creation datetime(6) not null,
        date_modification datetime(6) not null,
        id bigint not null auto_increment,
        version bigint not null,
        nom varchar(60) not null,
        prenom varchar(60) not null,
        primary key (id)
    ) engine=InnoDB;

    create table catalogue.categorie (
        date_creation datetime(6) not null,
        date_modification datetime(6) not null,
        id bigint not null auto_increment,
        version bigint not null,
        nom varchar(50) not null,
        primary key (id)
    ) engine=InnoDB;

    create table catalogue.film (
        annee_sortie smallint,
        cout_remplacement decimal(8,2) not null,
        duree_minutes integer,
        date_creation datetime(6) not null,
        date_modification datetime(6) not null,
        id bigint not null auto_increment,
        langue_id bigint not null,
        langue_originale_id bigint,
        version bigint not null,
        classification varchar(10) check (classification in ('G','PG','PG_13','R','NC_17')),
        titre varchar(200) not null,
        description TEXT,
        primary key (id)
    ) engine=InnoDB;

    create table catalogue.film_acteur (
        acteur_id bigint not null,
        film_id bigint not null,
        primary key (acteur_id, film_id)
    ) engine=InnoDB;

    create table catalogue.film_bonus (
        film_id bigint not null,
        bonus varchar(20) not null check (bonus in ('BANDE_ANNONCE','COMMENTAIRES','SCENES_COUPEES','COULISSES')),
        primary key (film_id, bonus)
    ) engine=InnoDB;

    create table catalogue.film_categorie (
        categorie_id bigint not null,
        film_id bigint not null,
        primary key (categorie_id, film_id)
    ) engine=InnoDB;

    create table catalogue.langue (
        code varchar(5) not null,
        date_creation datetime(6) not null,
        date_modification datetime(6) not null,
        id bigint not null auto_increment,
        version bigint not null,
        nom varchar(40) not null,
        primary key (id)
    ) engine=InnoDB;

    create index idx_acteur_nom 
       on catalogue.acteur (nom);

    alter table catalogue.categorie 
       add constraint uk_categorie_nom unique (nom);

    create index idx_film_titre 
       on catalogue.film (titre);

    alter table catalogue.langue 
       add constraint uk_langue_code unique (code);

    create table commerce.client (
        actif bit not null,
        date_inscription date not null,
        adresse_id bigint,
        boutique_inscription_id bigint not null,
        date_creation datetime(6) not null,
        date_modification datetime(6) not null,
        id bigint not null auto_increment,
        version bigint not null,
        numero_carte varchar(20) not null,
        telephone varchar(25),
        nom varchar(60) not null,
        prenom varchar(60) not null,
        email varchar(120),
        primary key (id)
    ) engine=InnoDB;

    create table commerce.exemplaire (
        date_acquisition date,
        boutique_id bigint not null,
        date_creation datetime(6) not null,
        date_modification datetime(6) not null,
        film_id bigint not null,
        id bigint not null auto_increment,
        version bigint not null,
        etat varchar(15) not null check (etat in ('NEUF','BON','USE','ENDOMMAGE','PERDU','RETIRE')),
        code_barre varchar(30) not null,
        primary key (id)
    ) engine=InnoDB;

    create table commerce.location (
        prix_applique decimal(8,2) not null,
        boutique_id bigint not null,
        client_id bigint not null,
        date_creation datetime(6) not null,
        date_location datetime(6) not null,
        date_modification datetime(6) not null,
        date_retour datetime(6),
        date_retour_prevue datetime(6) not null,
        employe_id bigint not null,
        exemplaire_id bigint not null,
        id bigint not null auto_increment,
        version bigint not null,
        statut varchar(15) not null check (statut in ('EN_COURS','RETOURNEE','EN_RETARD','PERDUE')),
        primary key (id)
    ) engine=InnoDB;

    create table commerce.paiement (
        montant decimal(10,2) not null,
        boutique_id bigint not null,
        client_id bigint not null,
        date_creation datetime(6) not null,
        date_modification datetime(6) not null,
        date_paiement datetime(6) not null,
        employe_id bigint not null,
        id bigint not null auto_increment,
        location_id bigint,
        version bigint not null,
        mode varchar(20) not null check (mode in ('ESPECES','CARTE_BANCAIRE','MOBILE_MONEY')),
        type varchar(20) not null check (type in ('LOCATION','PENALITE_RETARD','PERTE','REMBOURSEMENT')),
        primary key (id)
    ) engine=InnoDB;

    create table commerce.tarif (
        date_debut date not null,
        date_fin date,
        duree_jours integer not null,
        penalite_jour decimal(8,2) not null,
        prix_location decimal(8,2) not null,
        boutique_id bigint not null,
        date_creation datetime(6) not null,
        date_modification datetime(6) not null,
        film_id bigint not null,
        id bigint not null auto_increment,
        version bigint not null,
        primary key (id)
    ) engine=InnoDB;

    create index idx_client_nom 
       on commerce.client (nom);

    alter table commerce.client 
       add constraint uk_client_carte unique (numero_carte);

    alter table commerce.client 
       add constraint uk_client_email unique (email);

    create index idx_exemplaire_boutique_film 
       on commerce.exemplaire (boutique_id, film_id);

    alter table commerce.exemplaire 
       add constraint uk_exemplaire_code_barre unique (code_barre);

    create index idx_location_client 
       on commerce.location (client_id);

    create index idx_location_boutique_date 
       on commerce.location (boutique_id, date_location);

    create index idx_location_statut 
       on commerce.location (statut);

    create index idx_paiement_boutique_date 
       on commerce.paiement (boutique_id, date_paiement);

    create index idx_paiement_client 
       on commerce.paiement (client_id);

    alter table commerce.tarif 
       add constraint uk_tarif_boutique_film_debut unique (boutique_id, film_id, date_debut);

    create table reseau.adresse (
        latitude decimal(9,6),
        longitude decimal(9,6),
        date_creation datetime(6) not null,
        date_modification datetime(6) not null,
        id bigint not null auto_increment,
        version bigint not null,
        ville_id bigint not null,
        code_postal varchar(15),
        quartier varchar(60),
        ligne1 varchar(120) not null,
        ligne2 varchar(120),
        primary key (id)
    ) engine=InnoDB;

    create table reseau.affectation (
        date_debut date not null,
        date_fin date,
        boutique_id bigint not null,
        date_creation datetime(6) not null,
        date_modification datetime(6) not null,
        employe_id bigint not null,
        id bigint not null auto_increment,
        version bigint not null,
        role varchar(15) not null check (role in ('GERANT','VENDEUR','MAGASINIER')),
        primary key (id)
    ) engine=InnoDB;

    create table reseau.boutique (
        active bit not null,
        date_ouverture date,
        adresse_id bigint not null,
        date_creation datetime(6) not null,
        date_modification datetime(6) not null,
        id bigint not null auto_increment,
        version bigint not null,
        code varchar(10) not null,
        telephone varchar(25),
        nom varchar(100) not null,
        email varchar(120),
        primary key (id)
    ) engine=InnoDB;

    create table reseau.employe (
        actif bit not null,
        adresse_id bigint,
        date_creation datetime(6) not null,
        date_modification datetime(6) not null,
        id bigint not null auto_increment,
        version bigint not null,
        matricule varchar(20) not null,
        telephone varchar(25),
        login varchar(50) not null,
        nom varchar(60) not null,
        prenom varchar(60) not null,
        mot_de_passe_hash varchar(100),
        email varchar(120),
        photo_url varchar(255),
        primary key (id)
    ) engine=InnoDB;

    create table reseau.pays (
        code_iso varchar(2),
        date_creation datetime(6) not null,
        date_modification datetime(6) not null,
        id bigint not null auto_increment,
        version bigint not null,
        nom varchar(60) not null,
        primary key (id)
    ) engine=InnoDB;

    create table reseau.ville (
        date_creation datetime(6) not null,
        date_modification datetime(6) not null,
        id bigint not null auto_increment,
        pays_id bigint not null,
        version bigint not null,
        nom varchar(60) not null,
        primary key (id)
    ) engine=InnoDB;

    alter table reseau.affectation 
       add constraint uk_affectation unique (employe_id, boutique_id, role, date_debut);

    alter table reseau.boutique 
       add constraint uk_boutique_code unique (code);

    alter table reseau.employe 
       add constraint uk_employe_matricule unique (matricule);

    alter table reseau.employe 
       add constraint uk_employe_login unique (login);

    alter table reseau.employe 
       add constraint uk_employe_email unique (email);

    alter table reseau.pays 
       add constraint uk_pays_nom unique (nom);

    alter table reseau.ville 
       add constraint uk_ville_nom_pays unique (nom, pays_id);

    alter table catalogue.film 
       add constraint fk_film_langue 
       foreign key (langue_id) 
       references catalogue.langue (id);

    alter table catalogue.film 
       add constraint fk_film_langue_originale 
       foreign key (langue_originale_id) 
       references catalogue.langue (id);

    alter table catalogue.film_acteur 
       add constraint fk_fa_acteur 
       foreign key (acteur_id) 
       references catalogue.acteur (id);

    alter table catalogue.film_acteur 
       add constraint fk_fa_film 
       foreign key (film_id) 
       references catalogue.film (id);

    alter table catalogue.film_bonus 
       add constraint fk_fb_film 
       foreign key (film_id) 
       references catalogue.film (id);

    alter table catalogue.film_categorie 
       add constraint fk_fc_categorie 
       foreign key (categorie_id) 
       references catalogue.categorie (id);

    alter table catalogue.film_categorie 
       add constraint fk_fc_film 
       foreign key (film_id) 
       references catalogue.film (id);

    alter table commerce.client 
       add constraint fk_client_adresse 
       foreign key (adresse_id) 
       references reseau.adresse (id);

    alter table commerce.client 
       add constraint fk_client_boutique_inscription 
       foreign key (boutique_inscription_id) 
       references reseau.boutique (id);

    alter table commerce.exemplaire 
       add constraint fk_exemplaire_boutique 
       foreign key (boutique_id) 
       references reseau.boutique (id);

    alter table commerce.exemplaire 
       add constraint fk_exemplaire_film 
       foreign key (film_id) 
       references catalogue.film (id);

    alter table commerce.location 
       add constraint fk_location_boutique 
       foreign key (boutique_id) 
       references reseau.boutique (id);

    alter table commerce.location 
       add constraint fk_location_client 
       foreign key (client_id) 
       references commerce.client (id);

    alter table commerce.location 
       add constraint fk_location_employe 
       foreign key (employe_id) 
       references reseau.employe (id);

    alter table commerce.location 
       add constraint fk_location_exemplaire 
       foreign key (exemplaire_id) 
       references commerce.exemplaire (id);

    alter table commerce.paiement 
       add constraint fk_paiement_boutique 
       foreign key (boutique_id) 
       references reseau.boutique (id);

    alter table commerce.paiement 
       add constraint fk_paiement_client 
       foreign key (client_id) 
       references commerce.client (id);

    alter table commerce.paiement 
       add constraint fk_paiement_employe 
       foreign key (employe_id) 
       references reseau.employe (id);

    alter table commerce.paiement 
       add constraint fk_paiement_location 
       foreign key (location_id) 
       references commerce.location (id);

    alter table commerce.tarif 
       add constraint fk_tarif_boutique 
       foreign key (boutique_id) 
       references reseau.boutique (id);

    alter table commerce.tarif 
       add constraint fk_tarif_film 
       foreign key (film_id) 
       references catalogue.film (id);

    alter table reseau.adresse 
       add constraint fk_adresse_ville 
       foreign key (ville_id) 
       references reseau.ville (id);

    alter table reseau.affectation 
       add constraint fk_affectation_boutique 
       foreign key (boutique_id) 
       references reseau.boutique (id);

    alter table reseau.affectation 
       add constraint fk_affectation_employe 
       foreign key (employe_id) 
       references reseau.employe (id);

    alter table reseau.boutique 
       add constraint fk_boutique_adresse 
       foreign key (adresse_id) 
       references reseau.adresse (id);

    alter table reseau.employe 
       add constraint fk_employe_adresse 
       foreign key (adresse_id) 
       references reseau.adresse (id);

    alter table reseau.ville 
       add constraint fk_ville_pays 
       foreign key (pays_id) 
       references reseau.pays (id);
