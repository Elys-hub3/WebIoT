package com.elevage.elevageiot.backend.model;

import jakarta.validation.constraints.*;
import lombok.Builder;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequest {
    public String nom;

    public String prenom;

    @Email(message = "Email invalide")
    @NotBlank(message = "Email requis")
    public String email;

    public String telephone;

    @NotBlank(message = "Mot de passe requis")
    @Size(min = 8, message = "Minimum 8 caractères")
    public String password;

    public String role;

    // Champs Eleveur
    public String ferme;

    public String adresse;

    public String codePostal;

    public String entreprise;
    
    public String sigle;
}
