package com.elevage.elevageiot.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.elevage.elevageiot.backend.model.Admin;


public interface AdminRepository extends JpaRepository<Admin, Long> {
    
}
