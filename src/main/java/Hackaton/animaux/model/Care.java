package Hackaton.animaux.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Care {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String description;

    protected Care(){
    }

    public Care(String name, String description ){
        this.name = name;
        this.description = description;
    }

    public Integer getId() {return id;}
    public String getName() {return name;}
    public String getDescription() {return description;}


}
