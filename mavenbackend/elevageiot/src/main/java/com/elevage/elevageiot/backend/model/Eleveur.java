package com.elevage.elevageiot.backend.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.DiscriminatorValue;
import lombok.Getter;
import lombok.Setter;

@Entity
@DiscriminatorValue("ELEVEUR")
@Getter
@Setter

public class Eleveur extends User {
    @Column
    private String ferme;

    @Column
    private String adresse;

    @Column
    private String codePostal;

    @Column
    private String entreprise;

    @Column
    private String sigle;

    private boolean active = false;
    
}
