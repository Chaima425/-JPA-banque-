package fr.diginamic.entites;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import javax.persistence.*;

@Entity
@Table(name = "CLIENTBANQUE")
public class ClientBanque {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "NOM")
    private String nom;

    @Column(name = "PRENOM")
    private String prenom;

    @Column(name = "DATE_NAISSANCE")
    private LocalDate dateNaissance;


    // Relation ClientBanque - Adresse
    // Adresse est une classe @Embeddable
    @Embedded
    private Adresse adresse;


    // Relation ClientBanque (N) ---- (N) Compte
    // Permet un compte partagé par plusieurs clients
    @ManyToMany
    @JoinTable(
            name = "CLIENT_COMPTE",
            joinColumns = @JoinColumn(name = "ID_CLIENT"),
            inverseJoinColumns = @JoinColumn(name = "ID_COMPTE")
    )
    private Set<Compte> comptes = new HashSet<>();


    public ClientBanque() {
    }


    public ClientBanque(String nom, String prenom, LocalDate dateNaissance, Adresse adresse) {
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
        this.adresse = adresse;
    }


    public int getId() {
        return id;
    }


    public String getNom() {
        return nom;
    }


    public void setNom(String nom) {
        this.nom = nom;
    }


    public String getPrenom() {
        return prenom;
    }


    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }


    public LocalDate getDateNaissance() {
        return dateNaissance;
    }


    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
    }


    public Adresse getAdresse() {
        return adresse;
    }


    public void setAdresse(Adresse adresse) {
        this.adresse = adresse;
    }


    public Set<Compte> getComptes() {
        return comptes;
    }


    public void setComptes(Set<Compte> comptes) {
        this.comptes = comptes;
    }


   public void ajouterCompte(Compte compte) {
    comptes.add(compte);
    }
}