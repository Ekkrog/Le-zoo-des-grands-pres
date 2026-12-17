package Hackaton.animaux.repository;

import Hackaton.animaux.model.Care;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CareRepository extends JpaRepository<Care, Integer> {

    List<Care> findByName(String name);

}
