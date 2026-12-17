package Hackaton.animaux.service;

import Hackaton.animaux.model.Animal;
import Hackaton.animaux.repository.AnimalRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

// Le métier : ce qu'on cherche parmi les animaux. Ni HTTP ni JSON ici.
@Service
public class AnimalService {
    private final AnimalRepository animalRepository;

    public AnimalService(AnimalRepository animalRepository) {
        this.animalRepository = animalRepository;
    }

    public List<Animal> findAll() {
        return animalRepository.findAll();
    }

    // Modification et ajout de findByName() et create()
    public List<Animal> findByName(String name){
        return animalRepository.findByNameContainingIgnoreCase(name);
    }

   public Animal create(Animal animal){
        return animalRepository.save(animal);
   }
}
