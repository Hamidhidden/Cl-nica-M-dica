package com.proyecto.clinica.service;

import com.proyecto.clinica.model.Cita;
import com.proyecto.clinica.model.EstadoCita;
import com.proyecto.clinica.model.Paciente;
import com.proyecto.clinica.repository.CitaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CitaServiceTest {

    @Mock
    private CitaRepository citaRepository;

    @Mock
    private NotificacionService notificacionService;

    @InjectMocks
    private CitaService citaService;

    private Cita cita1;
    private Cita cita2;

    @BeforeEach
    void setUp() {
        Paciente p1 = new Paciente();
        p1.setNombre("Hamid");
        
        cita1 = new Cita();
        cita1.setId(1L);
        cita1.setEstado(EstadoCita.PENDIENTE);
        cita1.setPaciente(p1);
        cita1.setFechaHora(LocalDateTime.now().plusDays(1));

        cita2 = new Cita();
        cita2.setId(2L);
        cita2.setEstado(EstadoCita.CONFIRMADA);
        cita2.setPaciente(p1);
        cita2.setFechaHora(LocalDateTime.now().plusDays(2));
    }

    @Test
    void testFindAll() {
        when(citaRepository.findAll()).thenReturn(Arrays.asList(cita1, cita2));

        List<Cita> result = citaService.findAll();

        assertEquals(2, result.size());
        verify(citaRepository, times(1)).findAll();
    }

    @Test
    void testFindById() {
        when(citaRepository.findById(1L)).thenReturn(Optional.of(cita1));

        Optional<Cita> result = citaService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals(EstadoCita.PENDIENTE, result.get().getEstado());
        verify(citaRepository, times(1)).findById(1L);
    }
}
