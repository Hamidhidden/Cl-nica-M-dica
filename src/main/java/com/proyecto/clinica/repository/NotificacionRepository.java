package com.proyecto.clinica.repository;

import com.proyecto.clinica.model.Notificacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NotificacionRepository extends JpaRepository<Notificacion, Long> {
    List<Notificacion> findByLeidaFalseOrderByFechaDesc();
    List<Notificacion> findTop10ByOrderByFechaDesc();
}
