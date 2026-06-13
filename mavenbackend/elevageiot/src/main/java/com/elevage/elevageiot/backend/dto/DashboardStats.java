package com.elevage.elevageiot.backend.dto;

public record DashboardStats(
    long totalUsers,
    long totalEleveurs,
    long eleveursActifs,
    long eleveursEnAttente,
    long totalAdmins
) {
    
}
