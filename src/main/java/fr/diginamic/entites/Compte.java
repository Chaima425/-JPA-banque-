package fr.diginamic.entites;

import java.util.HashSet;
import java.util.Set;

import javax.persistence.*;

@Entity
@Table(name = "COMPTE")
@Inheritance(strategy = InheritanceType.JOINED)
public class Compte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "NUMERO")
    private String numero;

    @Column(name = "SOLDE")
    private double solde;


    // Relation ClientBanque (N) ---- (N) Compte
    // Un compte peut appartenir à plusieurs clients
    // Un client peut avoir plusieurs comptes
    @ManyToMany(mappedBy = "comptes")
    private Set<ClientBanque> clients = new HashSet<>();


    // Relation Banque (1) ---- (1..*) Compte
    // Plusieurs comptes appartiennent à une banque
    @ManyToOne
    @JoinColumn(name = "ID_BANQUE")
    private Banque banque;


    // Relation Compte (1) ---- (1..*) Operation
    // Un compte possède plusieurs opérations
    @OneToMany(mappedBy = "compte", cascade = CascadeType.ALL)
    private Set<Operation> operations = new HashSet<>();


    public Compte() {
    }


    public Compte(String numero, double solde) {
        this.numero = numero;
        this.solde = solde;
    }


    public int getId() {
        return id;
    }


    public String getNumero() {
        return numero;
    }


    public void setNumero(String numero) {
        this.numero = numero;
    }


    public double getSolde() {
        return solde;
    }


    public void setSolde(double solde) {
        this.solde = solde;
    }


    public Set<ClientBanque> getClients() {
        return clients;
    }


    public void setClients(Set<ClientBanque> clients) {
        this.clients = clients;
    }


    public Banque getBanque() {
        return banque;
    }


    public void setBanque(Banque banque) {
        this.banque = banque;
    }


    public Set<Operation> getOperations() {
        return operations;
    }


    public void setOperations(Set<Operation> operations) {
        this.operations = operations;
    }


    public void ajouterOperation(Operation operation) {
        operations.add(operation);
        operation.setCompte(this);
    }


    public void ajouterClient(ClientBanque client) {
        clients.add(client);
        client.getComptes().add(this);
    }
}