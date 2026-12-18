package sn.ept.boutiques.commun;

/**
 * Noms des trois schémas MySQL du nouveau modèle.
 * Le graphe de dépendances est acyclique : commerce -> catalogue, commerce -> reseau.
 * Sous MySQL un schéma est un "catalog" JDBC : on utilise donc l'attribut catalog de @Table.
 */
public final class Schemas {
    public static final String CATALOGUE = "catalogue";
    public static final String RESEAU = "reseau";
    public static final String COMMERCE = "commerce";

    private Schemas() {
    }
}
