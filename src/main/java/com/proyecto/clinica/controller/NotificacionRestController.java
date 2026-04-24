package com.proyecto.clinica.controller;

import com.proyecto.clinica.model.Notificacion;
import com.proyecto.clinica.service.NotificacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/notificaciones")
public class NotificacionRestController {

    @Autowired
    private NotificacionService notificacionService;

    @GetMapping("/unread")
    public List<Notificacion> getUnread() {
        return notificacionService.getUnread();
    }

    @GetMapping("/recent")
    public List<Notificacion> getRecent() {
        return notificacionService.getRecent();
    }

    @PostMapping("/{id}/read")
    public void markAsRead(@PathVariable Long id) {
        notificacionService.markAsRead(id);
    }

    @PostMapping("/read-all")
    public void markAllAsRead() {
        notificacionService.markAllAsRead();
    }
}
