package com.proyecto.clinica.service;

import com.proyecto.clinica.model.Cita;
import com.proyecto.clinica.model.EstadoCita;
import com.proyecto.clinica.repository.CitaRepository;
import com.proyecto.clinica.repository.CitaSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

@Service
public class CitaService {

    @Autowired
    private CitaRepository citaRepository;

    @Autowired
    private NotificacionService notificacionService;

    @Scheduled(fixedRate = 3600000) // Every hour
    public void checkUpcomingAppointments() {
        LocalDateTime tomorrow = LocalDateTime.now().plusDays(1);
        LocalDateTime tomorrowEnd = tomorrow.plusHours(1);
        
        // Find appointments in approximately 24h
        List<Cita> upcoming = citaRepository.findAll().stream()
                .filter(c -> c.getFechaHora().isAfter(tomorrow) && c.getFechaHora().isBefore(tomorrowEnd))
                .filter(c -> c.getEstado() == EstadoCita.CONFIRMADA || c.getEstado() == EstadoCita.PENDIENTE)
                .toList();

        for (Cita c : upcoming) {
            notificacionService.create(
                "Recordatorio: Cita mañana con " + c.getPaciente().getNombre() + " a las " + c.getFechaHora().format(DateTimeFormatter.ofPattern("HH:mm")),
                "INFO"
            );
        }
    }

    public void notifyStatusChange(Cita cita) {
        notificacionService.create(
            "La cita #" + cita.getId() + " de " + cita.getPaciente().getNombre() + " ha cambiado a " + cita.getEstado(),
            "SUCCESS"
        );
    }

    public List<Cita> findAll() {
        return citaRepository.findAll();
    }

    public List<Cita> findAllFiltered(String search, EstadoCita estado, String especialidad, LocalDateTime start, LocalDateTime end) {
        Specification<Cita> spec = CitaSpecification.filterCitas(search, estado, especialidad, start, end);
        return citaRepository.findAll(spec);
    }

    public Optional<Cita> findById(Long id) {
        return citaRepository.findById(id);
    }

    public Cita save(Cita cita) {
        return citaRepository.save(cita);
    }

    public void deleteById(Long id) {
        citaRepository.deleteById(id);
    }

    public List<Cita> findByPacienteId(Long pacienteId) {
        return citaRepository.findByPacienteId(pacienteId);
    }

    public List<Cita> findByMedicoId(Long medicoId) {
        return citaRepository.findByMedicoId(medicoId);
    }

    public List<Cita> findTodayAppointments() {
        LocalDateTime start = LocalDateTime.now().withHour(0).withMinute(0).withSecond(0);
        LocalDateTime end = LocalDateTime.now().withHour(23).withMinute(59).withSecond(59);
        return citaRepository.findAll().stream()
                .filter(c -> c.getFechaHora().isAfter(start) && c.getFechaHora().isBefore(end))
                .toList();
    }

    @org.springframework.transaction.annotation.Transactional
    public void cancelPastAppointments() {
        citaRepository.cancelPastAppointments();
        notificacionService.create("Procedimiento automático: Se han cancelado las citas pasadas pendientes.", "INFO");
    }
}
