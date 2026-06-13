package com.elevage.elevageiot.backend.init;

import com.elevage.elevageiot.backend.model.Role;
import com.elevage.elevageiot.backend.model.Permission;
//import com.elevage.elevageiot.backend.model.Admin;
import com.elevage.elevageiot.backend.repository.RoleRepository;
import com.elevage.elevageiot.backend.repository.PermissionRepository;
//import com.elevage.elevageiot.backend.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    
    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;

    @Override
    public void run(String... args) {

        if (roleRepository.existsByName("ADMIN")) {
            return; // déjà initialisé
        }
        if (roleRepository.existsByName("ELEVEUR")) {
            return; // déjà initialisé
        }

        // Permissions
        Permission validateUser = permissionRepository.save(
                Permission.builder().name("VALIDATE_USER").build()
        );

        Permission manageUsers = permissionRepository.save(
                Permission.builder().name("MANAGE_USERS").build()
        );

        Permission accessDashboard = permissionRepository.save(
                Permission.builder().name("ACCESS_DASHBOARD").build()
        );

        Permission viewReports = permissionRepository.save(
                Permission.builder().name("VIEW_REPORTS").build()
        );

        Permission manageAnimals = permissionRepository.save(
                Permission.builder().name("MANAGE_ANIMALS").build()
        );

        Permission viewReproduction = permissionRepository.save(
                Permission.builder().name("VIEW_REPRODUCTION").build()
        );

        Permission viewHealth = permissionRepository.save(
            Permission.builder().name("VIEW_HEALTH").build()
    );

        // Roles
        Role admin = Role.builder()
                .name("ADMIN")
                .permissions(Set.of(validateUser, manageUsers, accessDashboard))
                .build();

        Role eleveur = Role.builder()
                .name("ELEVEUR")
                .permissions(Set.of(accessDashboard, viewReports, viewHealth, viewReproduction, manageAnimals))
                .build();

        roleRepository.save(admin);
        roleRepository.save(eleveur);
    }


}