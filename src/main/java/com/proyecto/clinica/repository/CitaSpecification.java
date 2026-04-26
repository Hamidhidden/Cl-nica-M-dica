package com.proyecto.clinica.repository;

import com.proyecto.clinica.model.Cita;
import com.proyecto.clinica.model.EstadoCita;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CitaSpecification {

    public static Specification<Cita> filterCitas(String search, EstadoCita estado, String especialidad, LocalDateTime start, LocalDateTime end) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (search != null && !search.isEmpty()) {
                String likeSearch = "%" + search.toLowerCase() + "%";
                Predicate searchPredicate = cb.or(
                    cb.like(cb.lower(root.get("paciente").get("nombre")), likeSearch),
                    cb.like(cb.lower(root.get("paciente").get("apellidos")), likeSearch),
                    cb.like(cb.lower(root.get("paciente").get("dni")), likeSearch),
                    cb.like(cb.lower(root.get("medico").get("nombre")), likeSearch),
                    cb.like(cb.lower(root.get("medico").get("apellidos")), likeSearch)
                );
                predicates.add(searchPredicate);
            }

            if (estado != null) {
                predicates.add(cb.equal(root.get("estado"), estado));
            }

            if (especialidad != null && !especialidad.isEmpty()) {
                predicates.add(cb.equal(root.get("medico").get("especialidad"), especialidad));
            }

            if (start != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("fechaHora"), start));
            }

            if (end != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("fechaHora"), end));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
