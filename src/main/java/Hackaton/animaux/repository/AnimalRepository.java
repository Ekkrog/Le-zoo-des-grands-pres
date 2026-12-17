
package Hackaton.animaux.repository;

import Hackaton.animaux.model.Animal;

import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;

public interface AnimalRepository extends JpaRepository<Animal, Integer> {
    List<Animal> findByNameContainingIgnoreCase(String name);
    List<Animal> findBySpeciesId(Integer speciesId);
    boolean existsBySpeciesId(Integer speciesId);
}

