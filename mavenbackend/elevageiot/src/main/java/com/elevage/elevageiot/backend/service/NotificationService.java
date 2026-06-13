package com.elevage.elevageiot.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import com.elevage.elevageiot.backend.dto.DashboardStats;

@Service
public class NotificationService {
    @Autowired
    private DashboardService dashboardService;

    private final SimpMessagingTemplate messagingTemplate;

    public NotificationService(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }


    public void notifyDashboardUpdate() {
        DashboardStats stats = dashboardService.getStats();

        messagingTemplate.convertAndSend(
            "/topic/admin/dashboard",
            stats
        );
    }
}
