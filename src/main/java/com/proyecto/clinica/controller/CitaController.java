package com.proyecto.clinica.controller;

import com.proyecto.clinica.model.Cita;
import com.proyecto.clinica.model.EstadoCita;
import com.proyecto.clinica.service.CitaService;
import com.proyecto.clinica.service.MedicoService;
import com.proyecto.clinica.service.PacienteService;
import com.itextpdf.kernel.pdf.*;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.*;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@Controller
@RequestMapping("/citas")
public class CitaController {

    @Autowired
    private CitaService citaService;
    
    @Autowired
    private PacienteService pacienteService;
    
    @Autowired
    private MedicoService medicoService;

    @GetMapping
    public String listarCitas(Model model) {
        model.addAttribute("citas", citaService.findAll());
        model.addAttribute("especialidades", medicoService.findAllEspecialidades());
        model.addAttribute("estados", com.proyecto.clinica.model.EstadoCita.values());
        return "citas/list";
    }

    @GetMapping("/calendario")
    public String verCalendario() {
        return "citas/calendar";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("cita", new Cita());
        model.addAttribute("pacientes", pacienteService.findAll());
        model.addAttribute("medicos", medicoService.findAll());
        return "citas/form";
    }

    @PostMapping("/guardar")
    public String guardarCita(@Valid @ModelAttribute("cita") Cita cita, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("pacientes", pacienteService.findAll());
            model.addAttribute("medicos", medicoService.findAll());
            return "citas/form";
        }
        citaService.save(cita);
        citaService.notifyStatusChange(cita);
        return "redirect:/citas";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Cita cita = citaService.findById(id).orElseThrow(() -> new IllegalArgumentException("ID inválido: " + id));
        model.addAttribute("cita", cita);
        model.addAttribute("pacientes", pacienteService.findAll());
        model.addAttribute("medicos", medicoService.findAll());
        return "citas/form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarCita(@PathVariable Long id) {
        citaService.deleteById(id);
        return "redirect:/citas?success";
    }

    @GetMapping("/exportar/pdf")
    public void exportToPdf(HttpServletResponse response) throws IOException {
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=citas_reporte.pdf");

        PdfWriter writer = new PdfWriter(response.getOutputStream());
        PdfDocument pdf = new PdfDocument(writer);
        Document document = new Document(pdf);

        document.add(new Paragraph("REPORTE DE CITAS MÉDICAS").setBold().setFontSize(18));
        document.add(new Paragraph("Clínica Médica - Gestión Integral").setItalic());

        Table table = new Table(4);
        table.addHeaderCell("ID");
        table.addHeaderCell("Fecha");
        table.addHeaderCell("Paciente");
        table.addHeaderCell("Médico");

        List<Cita> list = citaService.findAll();
        for (Cita c : list) {
            table.addCell(c.getId().toString());
            table.addCell(c.getFechaHora().toString());
            table.addCell(c.getPaciente().getNombre());
            table.addCell(c.getMedico().getNombre());
        }
        document.add(table);
        document.close();
    }

    @PostMapping("/mantenimiento")
    @ResponseBody
    public String mantenimiento() {
        citaService.cancelPastAppointments();
        return "Mantenimiento ejecutado: citas pasadas canceladas.";
    }
}
