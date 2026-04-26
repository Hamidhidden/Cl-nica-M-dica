package com.proyecto.clinica.dto;

import java.util.Map;

public class DashboardData {
    private long totalAppointments;
    private long completedAppointments;
    private long pendingAppointments;
    private long totalPatients;
    
    private Map<String, Long> appointmentsPerWeek;
    private Map<String, Long> statusDistribution;
    private Map<String, Long> appointmentsPerDoctor;

    public DashboardData() {}

    // Getters and Setters
    public long getTotalAppointments() { return totalAppointments; }
    public void setTotalAppointments(long totalAppointments) { this.totalAppointments = totalAppointments; }

    public long getCompletedAppointments() { return completedAppointments; }
    public void setCompletedAppointments(long completedAppointments) { this.completedAppointments = completedAppointments; }

    public long getPendingAppointments() { return pendingAppointments; }
    public void setPendingAppointments(long pendingAppointments) { this.pendingAppointments = pendingAppointments; }

    public long getTotalPatients() { return totalPatients; }
    public void setTotalPatients(long totalPatients) { this.totalPatients = totalPatients; }

    public Map<String, Long> getAppointmentsPerWeek() { return appointmentsPerWeek; }
    public void setAppointmentsPerWeek(Map<String, Long> appointmentsPerWeek) { this.appointmentsPerWeek = appointmentsPerWeek; }

    public Map<String, Long> getStatusDistribution() { return statusDistribution; }
    public void setStatusDistribution(Map<String, Long> statusDistribution) { this.statusDistribution = statusDistribution; }

    public Map<String, Long> getAppointmentsPerDoctor() { return appointmentsPerDoctor; }
    public void setAppointmentsPerDoctor(Map<String, Long> appointmentsPerDoctor) { this.appointmentsPerDoctor = appointmentsPerDoctor; }
}
