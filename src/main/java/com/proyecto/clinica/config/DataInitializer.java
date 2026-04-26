package com.proyecto.clinica.config;

import com.proyecto.clinica.model.Usuario;
import com.proyecto.clinica.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder, com.proyecto.clinica.repository.MedicoRepository medicoRepository) {
        return args -> {
            if (usuarioRepository.findByUsername("admin").isEmpty()) {
                usuarioRepository.save(new Usuario("admin", passwordEncoder.encode("admin123"), "ROLE_ADMIN"));
            }
            if (usuarioRepository.findByUsername("doctor").isEmpty()) {
                usuarioRepository.save(new Usuario("doctor", passwordEncoder.encode("doctor123"), "ROLE_DOCTOR"));
            }
            if (usuarioRepository.findByUsername("medicos").isEmpty()) {
                usuarioRepository.save(new Usuario("medicos", passwordEncoder.encode("medicos123"), "ROLE_DOCTOR"));
            }
            if (usuarioRepository.findByUsername("paciente").isEmpty()) {
                usuarioRepository.save(new Usuario("paciente", passwordEncoder.encode("123"), "ROLE_PACIENTE"));
                System.out.println(">>> Usuario 'paciente' (pass: 123) creado.");
            }
            
            if (medicoRepository.count() == 0) {
                String[][] doctores = {
                    {"Gregory", "House", "Diagnóstico Médico", "DOC-001"},
                    {"Derek", "Shepherd", "Neurocirugía", "DOC-002"},
                    {"Meredith", "Grey", "Cirugía General", "DOC-003"},
                    {"Shaun", "Murphy", "Cirugía Pediátrica", "DOC-004"},
                    {"John", "Dorian", "Medicina Interna", "DOC-005"},
                    {"Cristina", "Yang", "Cirugía Cardiotorácica", "DOC-006"},
                    {"Stephen", "Strange", "Neurocirugía", "DOC-007"},
                    {"Leonard", "McCoy", "Medicina Espacial", "DOC-008"},
                    {"Michaela", "Quinn", "Medicina General", "DOC-009"},
                    {"Julius", "Hibbert", "Medicina Familiar", "DOC-010"}
                };
                
                for (String[] doc : doctores) {
                    com.proyecto.clinica.model.Medico m = new com.proyecto.clinica.model.Medico();
                    m.setNombre(doc[0]);
                    m.setApellidos(doc[1]);
                    m.setEspecialidad(doc[2]);
                    m.setNumeroColegiado(doc[3]);
                    m.setFoto("https://ui-avatars.com/api/?name=" + doc[0] + "+" + doc[1] + "&background=random&color=fff");
                    medicoRepository.save(m);
                }
                System.out.println(">>> 10 Médicos famosos insertados automáticamente.");
            }
        };
    }
}
