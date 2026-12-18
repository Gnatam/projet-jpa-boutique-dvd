package sn.ept.testjpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import sn.ept.testjpa.entities.Actor;

import java.util.List;

/**
 * I-5) Affiche la liste des acteurs de la table stock.actor via JPA.
 */
public class ListActeur {

    public static void main(String[] args) {
        // 1. Création de la fabrique à partir de l'unité de persistance définie dans persistence.xml
        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("boutiquePU");
             EntityManager em = emf.createEntityManager()) {

            // 2. Requête JPQL : on interroge l'entité Actor, pas la table
            List<Actor> acteurs = em
                    .createQuery("SELECT a FROM Actor a ORDER BY a.lastName, a.firstName", Actor.class)
                    .getResultList();

            // 3. Affichage
            System.out.println("==============================================");
            System.out.printf("  LISTE DES ACTEURS (%d)%n", acteurs.size());
            System.out.println("==============================================");
            System.out.printf("%-5s %-15s %-15s%n", "ID", "PRENOM", "NOM");
            System.out.println("----------------------------------------------");
            for (Actor a : acteurs) {
                System.out.printf("%-5d %-15s %-15s%n", a.getActorId(), a.getFirstName(), a.getLastName());
            }
            System.out.println("----------------------------------------------");
            System.out.println("Total : " + acteurs.size() + " acteurs");
        }
    }
}
