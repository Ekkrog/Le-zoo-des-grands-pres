
package Hackaton.animaux.repository;

import Hackaton.animaux.model.Animal;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;

public interface AnimalRepository extends JpaRepository<Animal, Integer> {

    // Les animaux et leur espèce, lus en une seule requête
    @Override
    @EntityGraph(attributePaths = "species")
    List<Animal> findAll();

    @EntityGraph(attributePaths = "species")
    List<Animal> findByNameContainingIgnoreCase(String name);

    @EntityGraph(attributePaths = "species")
    List<Animal> findBySpeciesId(Integer speciesId);
}

