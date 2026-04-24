package com.proyecto.clinica.controller;

import com.proyecto.clinica.model.Paciente;
import com.proyecto.clinica.service.PacienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/pacientes")
public class PacienteController {

    @Autowired
    private PacienteService pacienteService;

    @GetMapping
    public String listarPacientes(Model model) {
        model.addAttribute("pacientes", pacienteService.findAll());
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
        } else if (paciente.getId() != null) {
            // Keep existing photo if no new one is uploaded
            pacienteService.findById(paciente.getId()).ifPresent(p -> paciente.setFoto(p.getFoto()));
        }

        pacienteService.save(paciente);
        return "redirect:/pacientes";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Paciente paciente = pacienteService.findById(id).orElseThrow(() -> new IllegalArgumentException("ID inválido: " + id));
        model.addAttribute("paciente", paciente);
        return "pacientes/form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarPaciente(@PathVariable Long id) {
        pacienteService.deleteById(id);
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
