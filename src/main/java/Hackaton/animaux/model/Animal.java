package Hackaton.animaux.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.List;

// Une entité : Hibernate relie cette classe à la table animal
@Entity
public class Animal {

    // La clé primaire : c'est la base qui donne le numéro
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private int age;

    // La clé étrangère : l'id de l'espèce, lu dans l colonne species_id
    private Integer speciesId;

    // Lu directement dans la colonne cares, de type TEXT[]
    private List<String> cares;

    // CONSTRUCTEUR pour Hibernate : il crée l'objet vide, puis le remplit avec la ligne lue
    protected Animal() {
    }

    // CONSTRUCTEUR pour nous : sans id, puisque c'est la base qui le donne
    public Animal(String name, int age, Integer speciesId, List<String> cares) {
        this.name = name;
        this.age = age;
        this.speciesId = speciesId;
        this.cares = cares;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Integer getSpeciesId() {
        return speciesId;
    }

    public List<String> getCares() {
        return cares;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setSpeciesId(Integer speciesId) {
        this.speciesId = speciesId;
    }

    public void setCares(List<String> cares) {
        this.cares = cares;
    }
}