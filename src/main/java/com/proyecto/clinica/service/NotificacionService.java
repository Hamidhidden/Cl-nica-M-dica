package com.proyecto.clinica.service;

import com.proyecto.clinica.model.Notificacion;
import com.proyecto.clinica.repository.NotificacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NotificacionService {

    @Autowired
    private NotificacionRepository notificacionRepository;

    public Notificacion create(String mensaje, String tipo) {
        return notificacionRepository.save(new Notificacion(mensaje, tipo));
    }

    public List<Notificacion> getUnread() {
        return notificacionRepository.findByLeidaFalseOrderByFechaDesc();
    }

    public List<Notificacion> getRecent() {
        return notificacionRepository.findTop10ByOrderByFechaDesc();
    }

    public void markAsRead(Long id) {
        notificacionRepository.findById(id).ifPresent(n -> {
            n.setLeida(true);
            notificacionRepository.save(n);
        });
    }

    public void markAllAsRead() {
        List<Notificacion> unread = notificacionRepository.findByLeidaFalseOrderByFechaDesc();
        unread.forEach(n -> n.setLeida(true));
        notificacionRepository.saveAll(unread);
    }
}
