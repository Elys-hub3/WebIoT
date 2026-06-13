package com.elevage.elevageiot.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.elevage.elevageiot.backend.model.Role;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(String name);

    boolean existsByName(String name);
}