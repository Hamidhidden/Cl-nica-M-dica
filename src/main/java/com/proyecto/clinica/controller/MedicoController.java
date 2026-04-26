package com.proyecto.clinica.controller;

import com.proyecto.clinica.model.Medico;
import com.proyecto.clinica.service.MedicoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/medicos")
public class MedicoController {

    @Autowired
    private MedicoService medicoService;

    @GetMapping
    public String listarMedicos(Model model) {
        model.addAttribute("medicos", medicoService.findAll());
        return "medicos/list";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("medico", new Medico());
        return "medicos/form";
    }

    @PostMapping("/guardar")
    public String guardarMedico(@Valid @ModelAttribute("medico") Medico medico, BindingResult result, @RequestParam(value = "fotoFile", required = false) org.springframework.web.multipart.MultipartFile fotoFile, Model model) {
        if (result.hasErrors()) {
            return "medicos/form";
        }

        if (fotoFile != null && !fotoFile.isEmpty()) {
            try {
                byte[] bytes = fotoFile.getBytes();
                String base64 = java.util.Base64.getEncoder().encodeToString(bytes);
                medico.setFoto("data:" + fotoFile.getContentType() + ";base64," + base64);
            } catch (java.io.IOException e) {
                e.printStackTrace();
            }
        }
        if (medico.getId() != null) {
            medicoService.findById(medico.getId()).ifPresent(m -> {
                if (fotoFile == null || fotoFile.isEmpty()) {
                    medico.setFoto(m.getFoto());
                }
                medico.setUsername(m.getUsername());
            });
        }
        
        if (medico.getUsername() == null || medico.getUsername().isEmpty()) {
            org.springframework.security.core.Authentication auth = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
            if (auth != null && auth.isAuthenticated() && !auth.getName().equals("anonymousUser")) {
                medico.setUsername(auth.getName());
            }
        }

        medicoService.save(medico);
        return "redirect:/medicos";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Medico medico = medicoService.findById(id).orElseThrow(() -> new IllegalArgumentException("ID inválido: " + id));
        org.springframework.security.core.Authentication auth = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        if (!isAdmin && !auth.getName().equals(medico.getUsername())) {
            return "redirect:/medicos";
        }
        model.addAttribute("medico", medico);
        return "medicos/form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarMedico(@PathVariable Long id) {
        Medico medico = medicoService.findById(id).orElse(null);
        if (medico != null) {
            org.springframework.security.core.Authentication auth = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
            boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
            if (isAdmin || auth.getName().equals(medico.getUsername())) {
                medicoService.deleteById(id);
            }
        }
        return "redirect:/medicos";
    }

    @Autowired
    private com.proyecto.clinica.service.CitaService citaService;

    @GetMapping("/dashboard/{id}")
    public String verDashboard(@PathVariable Long id, Model model) {
        Medico medico = medicoService.findById(id).orElseThrow(() -> new IllegalArgumentException("ID inválido: " + id));
        List<com.proyecto.clinica.model.Cita> allCitas = citaService.findByMedicoId(id);
        
        java.time.LocalDate today = java.time.LocalDate.now();
        List<com.proyecto.clinica.model.Cita> todayCitas = allCitas.stream()
                .filter(c -> c.getFechaHora().toLocalDate().equals(today))
                .sorted(java.util.Comparator.comparing(com.proyecto.clinica.model.Cita::getFechaHora))
                .toList();

        List<com.proyecto.clinica.model.Cita> pendingCitas = allCitas.stream()
                .filter(c -> c.getEstado() == com.proyecto.clinica.model.EstadoCita.PENDIENTE || c.getEstado() == com.proyecto.clinica.model.EstadoCita.CONFIRMADA)
                .filter(c -> !c.getFechaHora().toLocalDate().equals(today))
                .sorted(java.util.Comparator.comparing(com.proyecto.clinica.model.Cita::getFechaHora))
                .limit(10)
                .toList();

        model.addAttribute("medico", medico);
        model.addAttribute("todayCitas", todayCitas);
        model.addAttribute("pendingCitas", pendingCitas);
        return "medicos/dashboard";
    }
}
