package sn.ept.testjpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import sn.ept.testjpa.entities.Film;
import sn.ept.testjpa.entities.Store;

/**
 * Vérifie que toutes les entités générées sont correctement mappées :
 * compte les lignes de chaque entité et parcourt quelques associations.
 */
public class TestEntites {

    public static void main(String[] args) {
        String[] entites = {"Country", "City", "Address", "Customer", "Store", "Staff", "Rental", "Payment",
                "Language", "Category", "Actor", "Film", "FilmActor", "FilmCategory", "FilmText", "Inventory"};

        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("boutiquePU");
             EntityManager em = emf.createEntityManager()) {

            System.out.println("Nombre de lignes par entité :");
            for (String e : entites) {
                Long n = em.createQuery("SELECT COUNT(x) FROM " + e + " x", Long.class).getSingleResult();
                System.out.printf("  %-13s %6d%n", e, n);
            }

            // Navigation dans les associations (chargement LAZY)
            Film f = em.createQuery("SELECT f FROM Film f WHERE f.title = :t", Film.class)
                    .setParameter("t", "TERANGA EXPRESS").getSingleResult();
            System.out.println("\nFilm inséré en I-2 : " + f.getTitle() + " (" + f.getReleaseYear() + "), langue = "
                    + f.getLanguage().getName().trim() + ", langue originale = " + f.getOriginalLanguage().getName().trim());

            for (Store s : em.createQuery("SELECT s FROM Store s", Store.class).getResultList()) {
                System.out.println("Boutique " + s.getStoreId() + " : " + s.getAddress().getAddress() + ", "
                        + s.getAddress().getCity().getCity() + " (" + s.getAddress().getCity().getCountry().getCountry()
                        + "), gérant = " + s.getManagerStaff().getFirstName() + " " + s.getManagerStaff().getLastName());
            }
        }
    }
}
