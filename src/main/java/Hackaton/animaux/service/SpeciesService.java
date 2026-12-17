package Hackaton.animaux.service;

import Hackaton.animaux.model.Species;
import Hackaton.animaux.repository.SpeciesRepository;
import Hackaton.animaux.repository.AnimalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SpeciesService {
    private final SpeciesRepository repository;
    private final AnimalRepository animalRepository;   // NUEVO

    public SpeciesService(SpeciesRepository repository, AnimalRepository animalRepository) {
        this.repository = repository;
        this.animalRepository = animalRepository;
    }

    public List<Species> findAll(String name) {
        if (name == null || name.isBlank()) {
            return repository.findAll();
        }
        return repository.findByNameContainingIgnoreCase(name);
    }

    public boolean exists(Integer id) {
        return repository.existsById(id);
    }


    public boolean isUsed(Integer id) {
        return animalRepository.existsBySpeciesId(id);
    }


    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
