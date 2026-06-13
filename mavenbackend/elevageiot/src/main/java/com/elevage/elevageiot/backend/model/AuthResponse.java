package com.elevage.elevageiot.backend.model;

import lombok.Builder;
import lombok.Data;


@Data
@Builder
public class AuthResponse {
    public String token;
    public String role;

    public AuthResponse(String token, String role) {
        this.token = token;
        this.role = role;
    }
}
