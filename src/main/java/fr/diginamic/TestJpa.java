package fr.diginamic;

import java.time.LocalDate;
import java.time.LocalDateTime;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import fr.diginamic.entites.*;

public class TestJpa {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("banque");

        EntityManager em = emf.createEntityManager();


        em.getTransaction().begin();


        // Banque
        Banque banque = new Banque("BNP");


        // Adresse
        Adresse adresse = new Adresse(
                10,
                "Rue de Montpellier",
                34000,
                "Montpellier"
        );


        // Deux clients pour un même compte
        ClientBanque client1 = new ClientBanque(
                "Haddad",
                "Chaima",
                LocalDate.of(1996, 5, 10),
                adresse
        );


        ClientBanque client2 = new ClientBanque(
                "Dupont",
                "Jean",
                LocalDate.of(1990, 3, 15),
                adresse
        );


        // Compte partagé
        Compte compte = new Compte(
                "FR123456",
                2000
        );


        compte.setBanque(banque);

        client1.ajouterCompte(compte);
        client2.ajouterCompte(compte);


        // Compte Livret A
        LivretA livretA = new LivretA();
        livretA.setNumero("LA001");
        livretA.setSolde(5000);
        livretA.setTaux(2.5);
        livretA.setBanque(banque);


        // Compte Assurance Vie
        AssuranceVie assuranceVie = new AssuranceVie();
        assuranceVie.setNumero("AV001");
        assuranceVie.setSolde(10000);
        assuranceVie.setTaux(3);
        assuranceVie.setDateFin(LocalDate.of(2030, 12, 31));
        assuranceVie.setBanque(banque);


        // Opération classique
        Operation operation = new Operation(
                LocalDateTime.now(),
                100,
                "Retrait"
        );

        compte.ajouterOperation(operation);


        // Virement
        Virement virement = new Virement(
                LocalDateTime.now(),
                300,
                "Virement salaire",
                "EDF"
        );

        compte.ajouterOperation(virement);


        // Persist
        em.persist(banque);

        em.persist(client1);
        em.persist(client2);

        em.persist(compte);

        em.persist(livretA);
        em.persist(assuranceVie);


        em.getTransaction().commit();


        em.close();
        emf.close();


        System.out.println("Insertion terminée !");
    }
}