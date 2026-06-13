package com.elevage.elevageiot.backend.service;

import org.springframework.stereotype.Service;

import com.elevage.elevageiot.backend.dto.DashboardStats;
import com.elevage.elevageiot.backend.repository.UserRepository;
import com.elevage.elevageiot.backend.repository.EleveurRepository;

@Service
public class DashboardService {

    private final UserRepository userRepo;
    private final EleveurRepository eleveurRepo;

    public DashboardService(UserRepository userRepo,
                            EleveurRepository eleveurRepo) {
        this.userRepo = userRepo;
        this.eleveurRepo = eleveurRepo;
    }


    public DashboardStats getStats() {
        return new DashboardStats(
            userRepo.count(),
            userRepo.countByRole_Name("ELEVEUR"),
            eleveurRepo.countByActiveTrue(),  // ✅ OK
            eleveurRepo.countByActiveFalse(), // ✅ OK
            userRepo.countByRole_Name("ADMIN")
        );
    }
    
}
