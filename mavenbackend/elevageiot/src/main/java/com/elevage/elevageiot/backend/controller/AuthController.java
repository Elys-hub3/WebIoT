package com.elevage.elevageiot.backend.controller;

import com.elevage.elevageiot.backend.model.*;
import com.elevage.elevageiot.backend.repository.*;
import com.elevage.elevageiot.backend.service.*;
import com.elevage.elevageiot.backend.security.JwtUtils;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    @Autowired 
    private UserRepository userRepo;
    @Autowired 
    private RoleRepository roleRepo;
    @Autowired 
    private EleveurRepository eleveurRepo;
    @Autowired 
    private AdminRepository adminRepo;
    @Autowired 
    private PasswordEncoder passwordEncoder;
    @Autowired 
    private JwtUtils JwtUtils;
    @Autowired
    private SimpMessagingTemplate messagingTemplate;
    @Autowired
    private RefreshTokenRepository refreshTokenRepo;
    @Autowired
    private LoginLogRepository loginLogRepo;
    @Autowired
    private RefreshTokenService RefreshTokenService;
    
    private final UserDetailsService userDetailsService;

    public AuthController(UserDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }
    
    // ================= REFRESHTOKEN =================
    @PostMapping("/refresh")
    public Map<String,String> refresh(@RequestBody Map<String,String> body){

        String token = body.get("refreshToken");

        RefreshToken rt = RefreshTokenService.findByToken(token);
        RefreshTokenService.verifyExpiration(rt);

        UserDetails userDetails = userDetailsService.loadUserByUsername(rt.getToken());
        String newToken = JwtUtils.generateToken(userDetails);

        return Map.of("token", newToken);
    }

    // ================= REGISTER =================
    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest req) {

        if (userRepo.existsByEmail(req.getEmail())) {
            throw new RuntimeException("Email already used");
        }

        Role role = roleRepo.findByName(req.getRole())
                .orElseThrow(() -> new RuntimeException("Role not found"));

        User user;

        if ("ELEVEUR".equals(req.getRole())) {
    
            Eleveur e = new Eleveur(); // ✅ IMPORTANT
    
            e.setNom(req.getNom());
            e.setPrenom(req.getPrenom());
            e.setEmail(req.getEmail());
            e.setTelephone(req.getTelephone());
            e.setPassword(passwordEncoder.encode(req.getPassword()));
            e.setRole(role);
    
            e.setFerme(req.getFerme());
            e.setAdresse(req.getAdresse());
            e.setCodePostal(req.getCodePostal());
            e.setEntreprise(req.getEntreprise());
            e.setSigle(req.getSigle());
            e.setActive(false);
    
            user = userRepo.save(e); // ✅ UNE SEULE SAUVEGARDE
    
        } else if ("ADMIN".equals(req.getRole())) {

            Admin a = new Admin();

            a.setNom(req.getNom());
            a.setPrenom(req.getPrenom());
            a.setEmail(req.getEmail());
            a.setTelephone(req.getTelephone());
            a.setPassword(passwordEncoder.encode(req.getPassword()));
            a.setRole(role);

            a.setAdmin(true);

            user = userRepo.save(a);

        } else {
    
            User u = new User();
    
            u.setNom(req.getNom());
            u.setPrenom(req.getPrenom());
            u.setEmail(req.getEmail());
            u.setTelephone(req.getTelephone());
            u.setPassword(passwordEncoder.encode(req.getPassword()));
            u.setRole(role);
    
            user = userRepo.save(u);
        }

        UserDetails userDetails = userDetailsService.loadUserByUsername(user.getEmail());

        String token = JwtUtils.generateToken(userDetails);

        return new AuthResponse(token, role.getName());
    }

    // ================= LOGIN =================
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody LoginRequest req, HttpServletRequest request) {

        User user = userRepo.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            throw new RuntimeException("Mot de passe incorrect");
        }
        
        LoginLog log = new LoginLog();
        log.setEmail(user.getEmail());
        log.setIp(request.getRemoteAddr());
        log.setDateLogin(LocalDateTime.now());
        
        loginLogRepo.save(log);

        UserDetails userDetails = userDetailsService.loadUserByUsername(user.getEmail());
        

        String token = JwtUtils.generateToken(userDetails);

        RefreshToken rt = RefreshTokenService.create(user);

        return Map.of(
                "token", token,
                "refreshToken", rt.getToken(),
                "role", user.getRole().getName(),
                "userId", user.getId(),
                "permissions", user.getRole().getPermissions()
                                    .stream()
                                    .map(Permission::getName)
                                    .toList()
        );
        
    }

    // ================= CHECK STATUS =================
    @GetMapping("/status")
    public boolean status(@AuthenticationPrincipal UserDetails userDetails) {

        return eleveurRepo.findByEmail(userDetails.getUsername())
            .map(Eleveur::isActive)
            .orElse(true); // not an Eleveur (e.g. Admin) → always active

    }
}

