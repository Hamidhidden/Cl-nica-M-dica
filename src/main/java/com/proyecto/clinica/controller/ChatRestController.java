package com.proyecto.clinica.controller;

import com.proyecto.clinica.service.AnalyticsService;
import com.proyecto.clinica.service.CitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/chat")
public class ChatRestController {

    @Autowired
    private AnalyticsService analyticsService;

    @Autowired
    private CitaService citaService;

    @PostMapping("/ask")
    public Map<String, String> ask(@RequestBody Map<String, String> payload) {
        String message = payload.get("message").toLowerCase().trim();
        String response = "";

        if (message.contains("hoy") || message.equals("citas hoy")) {
            var today = citaService.findTodayAppointments();
            if (today.isEmpty()) {
                response = "No hay citas programadas para hoy. ¡Un día tranquilo!";
            } else {
                StringBuilder sb = new StringBuilder("Para hoy tenemos " + today.size() + " citas: <br>");
                today.forEach(c -> sb.append("- <b>").append(c.getPaciente().getNombre())
                                    .append("</b> a las ").append(c.getFechaHora().format(java.time.format.DateTimeFormatter.ofPattern("HH:mm")))
                                    .append("<br>"));
                response = sb.toString();
            }
        } else if (message.contains("crear") || message.contains("nueva cita")) {
            response = "Puedes crear una nueva cita haciendo clic aquí: <a href='/citas/nuevo' class='btn btn-sm btn-link p-0'>Nueva Cita</a>";
        } else if (message.contains("paciente")) {
            response = "Puedes ver la lista completa de pacientes aquí: <a href='/pacientes' class='btn btn-sm btn-link p-0'>Ver Pacientes</a>";
        } else if (message.contains("hola") || message.contains("سلام")) {
            response = "¡Hola! Soy tu asistente de la Clínica. ¿En qué puedo ayudarte? Prueba preguntando 'citas hoy' o 'crear cita'.";
        } else {
            var stats = analyticsService.getDashboardData();
            response = "Actualmente gestionamos " + stats.getTotalAppointments() + " citas en total. ¿Necesitas ayuda con algo específico?";
        }

        Map<String, String> res = new HashMap<>();
        res.put("response", response);
        return res;
    }
}
