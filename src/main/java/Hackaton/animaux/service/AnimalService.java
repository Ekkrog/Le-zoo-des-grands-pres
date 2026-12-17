package Hackaton.animaux.service;

import Hackaton.animaux.model.Animal;
import Hackaton.animaux.model.Species;
import Hackaton.animaux.repository.AnimalRepository;
import Hackaton.animaux.repository.SpeciesRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Le métier : ce qu'on cherche parmi les animaux. Ni HTTP ni JSON ici.
@Service
public class AnimalService {
    private final AnimalRepository animalRepository;
    private final SpeciesRepository speciesRepository;

    public AnimalService(AnimalRepository animalRepository, SpeciesRepository speciesRepository) {
        this.animalRepository = animalRepository;
        this.speciesRepository = speciesRepository;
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

   public boolean delete(Integer id){
       if (!animalRepository.existsById(id)) {
           return false;
       }
       animalRepository.deleteById(id);
       return true;
   }

   public Animal update(Integer id, Animal data){
        Animal animal = animalRepository.findById(id).orElse(null);
        if (animal == null) {
            return null;
        }
        animal.setName(data.getName());
        animal.setAge(data.getAge());
        animal.setSpeciesId(data.getSpeciesId());
        animal.setCares(data.getCares());
        return animalRepository.save(animal);
   }
   public List<Animal> findBySpeciesName(String speciesName) {
       Species species = speciesRepository.findByNameIgnoreCase(speciesName).orElse(null);
       if (species == null) {
           return List.of();
       }
       return animalRepository.findBySpeciesId(species.getId());
   }
    public boolean speciesExists(Integer speciesId) {
        return speciesId != null && speciesRepository.existsById(speciesId);
    }
    public boolean exists(Integer id) {
        return animalRepository.existsById(id);
    }
}
