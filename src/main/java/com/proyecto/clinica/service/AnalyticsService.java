package com.proyecto.clinica.service;

import com.proyecto.clinica.dto.DashboardData;
import com.proyecto.clinica.model.Cita;
import com.proyecto.clinica.model.EstadoCita;
import com.proyecto.clinica.repository.CitaRepository;
import com.proyecto.clinica.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AnalyticsService {

    @Autowired
    private CitaRepository citaRepository;

    @Autowired
    private PacienteRepository pacienteRepository;

    public DashboardData getDashboardData() {
        DashboardData data = new DashboardData();
        List<Cita> allCitas = citaRepository.findAll();

        data.setTotalAppointments(allCitas.size());
        data.setCompletedAppointments(allCitas.stream().filter(c -> c.getEstado() == EstadoCita.COMPLETADA).count());
        data.setPendingAppointments(allCitas.stream().filter(c -> c.getEstado() == EstadoCita.PENDIENTE).count());
        data.setTotalPatients(pacienteRepository.count());

        // Appointments per Status
        data.setStatusDistribution(allCitas.stream()
                .collect(Collectors.groupingBy(c -> c.getEstado().name(), Collectors.counting())));

        // Appointments per Doctor
        data.setAppointmentsPerDoctor(allCitas.stream()
                .collect(Collectors.groupingBy(c -> c.getMedico().getNombre() + " " + c.getMedico().getApellidos(), Collectors.counting())));

        // Appointments per Week (simple group by date string for demo)
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        Map<String, Long> perDay = allCitas.stream()
                .sorted((a, b) -> a.getFechaHora().compareTo(b.getFechaHora()))
                .collect(Collectors.groupingBy(c -> c.getFechaHora().format(formatter), LinkedHashMap::new, Collectors.counting()));
        data.setAppointmentsPerWeek(perDay);

        return data;
    }
}
