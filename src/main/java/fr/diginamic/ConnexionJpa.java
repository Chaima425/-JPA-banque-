package fr.diginamic;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class ConnexionJpa {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("banque");

        EntityManager em = emf.createEntityManager();

        System.out.println("Connexion réussie !");

        em.close();
        emf.close();
    }
}