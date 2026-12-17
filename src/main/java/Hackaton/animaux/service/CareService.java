package Hackaton.animaux.service;

import Hackaton.animaux.model.Care;
import Hackaton.animaux.repository.CareRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CareService {
    private final CareRepository repository;

    public CareService(CareRepository repository) { this.repository = repository; }

    public List<Care> findAll(String name){
        if(name == null || name.isBlank()) {
            return repository.findAll();
        }
        return repository.findByName(name);
    }

    public Care create(Care care) {
        return repository.save(care);
    }
}
