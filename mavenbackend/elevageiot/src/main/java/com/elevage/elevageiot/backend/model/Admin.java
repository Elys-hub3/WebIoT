package com.elevage.elevageiot.backend.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.DiscriminatorValue;
import lombok.Getter;
import lombok.Setter;

@Entity
@DiscriminatorValue("ADMIN")
@Getter
@Setter

public class Admin extends User {
    @Column
    private LocalDate dateCreation;
    
    @Column
    private boolean Admin = false;

    @Column
    private boolean superAdmin;
}
