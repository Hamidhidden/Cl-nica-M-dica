package com.proyecto.clinica.repository;

import com.proyecto.clinica.model.Medico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MedicoRepository extends JpaRepository<Medico, Long> {
    @Query("SELECT DISTINCT m.especialidad FROM Medico m")
    List<String> findDistinctEspecialidades();
}
