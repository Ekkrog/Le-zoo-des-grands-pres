package Hackaton.animaux.controller;

import Hackaton.animaux.model.Care;
import Hackaton.animaux.service.CareService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@RestController
public class CareController {
    private final CareService service;

    public CareController(CareService service) { this.service = service;}

    @GetMapping("/cares")
    public ResponseEntity<Object> findAll(@RequestParam(required = false) String name) {

        List<Care> result = service.findAll(name);
            if(result.isEmpty()){
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("message", "Aucun soin trouvé pour le nom : " + name));
            } else {
                return ResponseEntity.ok(result);
            }

    }

    @PostMapping("/cares")
    public ResponseEntity<Care> create(@RequestBody Care care) {
        Care result = service.create(care);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }
}
