package com.elevage.elevageiot.backend.controller;

import com.elevage.elevageiot.backend.dto.DashboardStats;
import com.elevage.elevageiot.backend.model.*;
import com.elevage.elevageiot.backend.repository.*;
import com.elevage.elevageiot.backend.service.*;
import com.elevage.elevageiot.backend.security.JwtUtils;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "http://localhost:5173")
public class AdminController {
    @Autowired 
    private UserRepository userRepo;
    @Autowired 
    private RoleRepository roleRepo;
    @Autowired 
    private EleveurRepository eleveurRepo;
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
    private DashboardService dashboardService;
    @Autowired
    private NotificationService notificationService;
    

    // ================= ADMIN LIST USERS =================
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/users")
    public List<User> getUsers() {
        return userRepo.findAll();
    }

    // ================= ADMIN APPROVE ELEVEUR =================
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/approve/{id}")
    public void approve(@PathVariable Long id) {

        Eleveur e = eleveurRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Eleveur not found"));

        e.setActive(true);
        eleveurRepo.save(e);

        // 🔔 notification websocket
        messagingTemplate.convertAndSend(
                "/topic/validation/" + e.getId(),
                "Votre compte est maintenant activé"
        );
        notificationService.notifyDashboardUpdate();
    }
    
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/dashboard/stats")
    public DashboardStats getStats() {
        return dashboardService.getStats();
    }
    
}
