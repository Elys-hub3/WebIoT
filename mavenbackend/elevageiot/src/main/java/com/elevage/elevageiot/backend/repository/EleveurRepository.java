package com.elevage.elevageiot.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.elevage.elevageiot.backend.model.Eleveur;

import java.util.Optional;

public interface EleveurRepository extends JpaRepository<Eleveur, Long> {

    Optional<Eleveur> findByEmail(String email);

    long countByActiveTrue();
    long countByActiveFalse();
    
}
