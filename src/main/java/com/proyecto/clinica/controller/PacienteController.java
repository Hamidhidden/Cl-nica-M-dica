package com.proyecto.clinica.controller;

import com.proyecto.clinica.model.Paciente;
import com.proyecto.clinica.service.PacienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/pacientes")
public class PacienteController {

    @Autowired
    private PacienteService pacienteService;

    @GetMapping
    public String listarPacientes(@PageableDefault(size = 5) Pageable pageable, Model model) {
        model.addAttribute("pacientes", pacienteService.findAll(pageable));
        return "pacientes/list";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("paciente", new Paciente());
        return "pacientes/form";
    }

    @PostMapping("/guardar")
    public String guardarPaciente(@Valid @ModelAttribute("paciente") Paciente paciente, BindingResult result, @RequestParam(value = "fotoFile", required = false) org.springframework.web.multipart.MultipartFile fotoFile, Model model) {
        if (result.hasErrors()) {
            return "pacientes/form";
        }
        
        if (fotoFile != null && !fotoFile.isEmpty()) {
            try {
                byte[] bytes = fotoFile.getBytes();
                String base64 = java.util.Base64.getEncoder().encodeToString(bytes);
                paciente.setFoto("data:" + fotoFile.getContentType() + ";base64," + base64);
            } catch (java.io.IOException e) {
                e.printStackTrace();
            }
        }
        if (paciente.getId() != null) {
            pacienteService.findById(paciente.getId()).ifPresent(p -> {
                if (fotoFile == null || fotoFile.isEmpty()) {
                    paciente.setFoto(p.getFoto());
                }
                paciente.setUsername(p.getUsername());
            });
        }
        
        if (paciente.getUsername() == null || paciente.getUsername().isEmpty()) {
            org.springframework.security.core.Authentication auth = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
            if (auth != null && auth.isAuthenticated() && !auth.getName().equals("anonymousUser")) {
                paciente.setUsername(auth.getName());
            }
        }

        pacienteService.save(paciente);
        return "redirect:/pacientes";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Paciente paciente = pacienteService.findById(id).orElseThrow(() -> new IllegalArgumentException("ID inválido: " + id));
        org.springframework.security.core.Authentication auth = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
        boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        if (!isAdmin && !auth.getName().equals(paciente.getUsername())) {
            return "redirect:/pacientes";
        }
        model.addAttribute("paciente", paciente);
        return "pacientes/form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarPaciente(@PathVariable Long id) {
        Paciente paciente = pacienteService.findById(id).orElse(null);
        if (paciente != null) {
            org.springframework.security.core.Authentication auth = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
            boolean isAdmin = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
            if (isAdmin || auth.getName().equals(paciente.getUsername())) {
                pacienteService.deleteById(id);
            }
        }
        return "redirect:/pacientes";
    }

    @GetMapping("/perfil/{id}")
    public String verPerfil(@PathVariable Long id, Model model) {
        Paciente paciente = pacienteService.findById(id).orElseThrow(() -> new IllegalArgumentException("ID inválido: " + id));
        model.addAttribute("paciente", paciente);
        return "pacientes/profile";
    }

    @PostMapping("/perfil/{id}/notas")
    public String guardarNotas(@PathVariable Long id, @RequestParam("notas") String notas) {
        Paciente paciente = pacienteService.findById(id).orElseThrow(() -> new IllegalArgumentException("ID inválido: " + id));
        paciente.setNotas(notas);
        pacienteService.save(paciente);
        return "redirect:/pacientes/perfil/" + id;
    }
}
