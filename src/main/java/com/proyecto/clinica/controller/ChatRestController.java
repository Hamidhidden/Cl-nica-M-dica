package com.proyecto.clinica.controller;

import com.proyecto.clinica.service.AnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/chat")
public class ChatRestController {

    @Autowired
    private AnalyticsService analyticsService;

    @PostMapping("/ask")
    public Map<String, String> ask(@RequestBody Map<String, String> payload) {
        String message = payload.get("message").toLowerCase().trim();
        String response = "";

        var stats = analyticsService.getDashboardData();

        if (message.contains("hola") || message.contains("hi") || message.contains("سلام") || message.contains("hello")) {
            response = "¡Hola! Soy tu asistente virtual de la Clínica Médica (puedes hablarme en español, inglés o persا). ¿En qué puedo ayudarte hoy?";
        } else if (message.equals("si") || message.equals("yes") || message.equals("بله") || message.contains("claro") || message.contains("vale")) {
            response = "Genial. Hoy tenemos " + stats.getTotalAppointments() + " citas en total en el sistema. ¿Te gustaría ver las estadísticas detalladas en el Dashboard?";
        } else if (message.contains("cita") || message.contains("appointment") || message.contains("نوبت")) {
            if (message.contains("cuantas") || message.contains("how many") || message.contains("چند")) {
                response = "Actualmente hay " + stats.getTotalAppointments() + " citas registradas. " + stats.getPendingAppointments() + " están pendientes.";
            } else {
                response = "Las citas se gestionan en la pestaña 'Tabla de Citas'. ¿Quieres que te explique cómo crear una?";
            }
        } else if (message.contains("paciente") || message.contains("patient") || message.contains("بیمار")) {
            response = "Tenemos " + stats.getTotalPatients() + " pacientes registrados. Puedes verlos todos en la sección de Pacientes.";
        } else if (message.contains("gracias") || message.contains("thanks") || message.contains("ممنون")) {
            response = "¡De nada! Estoy aquí para ayudar. ¿Necesitas algo más?";
        } else if (message.contains("crear") || message.contains("create") || message.contains("ساخت")) {
            response = "Para crear una cita, ve a 'Gestion de Citas' -> 'Nueva Cita'. Solo necesitas elegir paciente, médico, fecha y motivo.";
        } else if (message.contains("ayuda") || message.contains("help") || message.contains("کمک")) {
            response = "Puedo ayudarte con: número de citas, información de pacientes, cómo crear una cita o mostrarte el Dashboard. ¿Qué prefieres?";
        } else {
            response = "Lo siento, mi base de conocimientos es limitada. Puedes preguntarme sobre 'citas', 'pacientes', 'crear una cita' o simplemente decir 'hola'. ¿Te gustaría saber el resumen de hoy?";
        }

        Map<String, String> res = new HashMap<>();
        res.put("response", response);
        return res;
    }
}
