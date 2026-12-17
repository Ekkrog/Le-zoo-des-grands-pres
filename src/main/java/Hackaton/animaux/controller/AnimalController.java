package Hackaton.animaux.controller;

import Hackaton.animaux.model.Animal;
import Hackaton.animaux.service.AnimalService;
// Le @RequestBody de Spring, pas celui de Swagger (io.swagger.v3.oas.annotations.parameters) :
// avec celui de Swagger, Spring ne lisait pas le JSON du corps, et POST /animals répondait 400.
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;

@RestController
public class AnimalController {
    private final AnimalService service;

    public AnimalController(AnimalService service) {
        this.service = service;
    }

    @GetMapping("/animals")
    public ResponseEntity<Object> findAll(@RequestParam(required = false) String name) {
        if (name != null) {
            List<Animal> result = service.findByName(name);

            if (result.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("error", "Aucun animal ne correspond à votre recherche"));
            } else {
                return ResponseEntity.ok(result);
            }
        }
        return ResponseEntity.ok(service.findAll());
    }

    // Les animaux avec leur espèce complète : l'animal porte déjà son espèce
    @GetMapping("/animals/with-species")
    public ResponseEntity<List<Animal>> findAllWithSpecies() {
        return ResponseEntity.ok(service.findAll());
    }

    @PostMapping("/animals")
    public ResponseEntity<Animal> create(@RequestBody Animal animal) {
        service.create(animal);
        return ResponseEntity.status(HttpStatus.CREATED).body(animal);
    }

    @DeleteMapping("/animals/{id}")
    public ResponseEntity<Object> delete(@PathVariable Integer id){
        if(service.delete(id)){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Animal introuvable.."));
        }
    }

