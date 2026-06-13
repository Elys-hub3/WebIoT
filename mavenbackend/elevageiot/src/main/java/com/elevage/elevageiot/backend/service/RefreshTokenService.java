package com.elevage.elevageiot.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.elevage.elevageiot.backend.model.*;
import com.elevage.elevageiot.backend.repository.*;
import java.time.Instant;
import java.util.UUID;

@Service
public class RefreshTokenService {
    @Autowired 
    public RefreshTokenRepository repo;

    public RefreshToken create(User user) {

        RefreshToken rt = new RefreshToken();
        rt.setUser(user);
        rt.setToken(UUID.randomUUID().toString());
        rt.setExpiryDate(Instant.now().plusSeconds(604800)); // 7 jours

        return repo.save(rt);
    }
    
    public RefreshToken verifyExpiration(RefreshToken token){
         if (token.getExpiryDate().isBefore(Instant.now())) {
         repo.delete(token);
	     throw new RuntimeException("Refresh token expired");
	 }
	 return token;
    }

    public RefreshToken findByToken(String token) {
        return repo.findByToken(token)
            .orElseThrow(() -> new RuntimeException("Refresh token introuvable"));
    }
}
