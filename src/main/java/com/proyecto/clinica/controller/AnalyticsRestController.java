package com.proyecto.clinica.controller;

import com.proyecto.clinica.dto.DashboardData;
import com.proyecto.clinica.service.AnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsRestController {

    @Autowired
    private AnalyticsService analyticsService;

    @GetMapping("/dashboard")
    public DashboardData getDashboard() {
        return analyticsService.getDashboardData();
    }
}
