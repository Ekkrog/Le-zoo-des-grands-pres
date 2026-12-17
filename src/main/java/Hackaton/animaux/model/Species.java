package Hackaton.animaux.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

// Une entité : Hibernate relie cette classe à la table species
@Entity
public class Species {

    // La clé primaire : c'est une base qui donne le numéro
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private String diet;
    private String origin;

    // CONSTRUCTEUR pour Hibernate : il cré l'objet vide, puis le remplit avec la ligne lue
    protected  Species() {
    }

    // CONSTRUCTEUR pour nous : sans id, puisque c'est la base qui le donne
    public Species(String name,String diet, String origin) {
        this.name = name;
        this.diet = diet;
        this.origin = origin;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDiet() {
        return diet;
    }

    public String getOrigin() {
        return origin;
    }
}
