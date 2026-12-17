package Hackaton.animaux.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import org.hibernate.annotations.CollectionIdJdbcTypeCode;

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

    // L'id de l'espèce : celui qu'on écrit, dans un POST ou un PUT
    @Column(name = "species_id")
    private Integer speciesId;

    // L'espèce complète, sur la même colonne : en lecture seule
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "species_id", insertable = false, updatable = false)
    private Species species;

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

    public Species getSpecies() {
        return species;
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