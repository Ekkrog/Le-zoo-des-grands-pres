package Hackaton.animaux.repository;

import Hackaton.animaux.model.Species;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

public interface SpeciesRepository extends JpaRepository<Species, Integer> {
}
