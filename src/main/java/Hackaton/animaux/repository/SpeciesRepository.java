package Hackaton.animaux.repository;

import Hackaton.animaux.model.Species;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;
import java.util.Optional;

public interface SpeciesRepository extends JpaRepository<Species, Integer> {
    List<Species> findByNameContainingIgnoreCase(String name);
    Optional<Species> findByNameIgnoreCase(String name);
}

