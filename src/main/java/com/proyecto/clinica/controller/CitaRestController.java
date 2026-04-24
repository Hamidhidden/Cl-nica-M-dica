package com.proyecto.clinica.controller;

import com.proyecto.clinica.model.Cita;
import com.proyecto.clinica.model.EstadoCita;
import com.proyecto.clinica.service.CitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/citas")
public class CitaRestController {

    @Autowired
    private CitaService citaService;

    @GetMapping
    public List<Cita> getCitas(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) EstadoCita estado,
            @RequestParam(required = false) String especialidad,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        
        return citaService.findAllFiltered(search, estado, especialidad, start, end);
    }

    @PatchMapping("/{id}/reschedule")
    public Cita reschedule(@PathVariable Long id, @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime newDate) {
        Cita cita = citaService.findById(id).orElseThrow(() -> new IllegalArgumentException("ID inválido: " + id));
        cita.setFechaHora(newDate);
        return citaService.save(cita);
    }

    @PostMapping("/{id}/complete")
    public Cita complete(@PathVariable Long id) {
        Cita cita = citaService.findById(id).orElseThrow(() -> new IllegalArgumentException("ID inválido: " + id));
        cita.setEstado(EstadoCita.COMPLETADA);
        citaService.notifyStatusChange(cita);
        return citaService.save(cita);
    }
}
