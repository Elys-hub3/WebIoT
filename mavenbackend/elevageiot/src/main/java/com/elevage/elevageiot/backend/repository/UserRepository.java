package com.elevage.elevageiot.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.elevage.elevageiot.backend.model.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    // Pour le login
    Optional<User> findByEmail(String email);

    // Vérifier si email existe (inscription)
    boolean existsByEmail(String email);

    long countByRole_Name(String role);
    
}
