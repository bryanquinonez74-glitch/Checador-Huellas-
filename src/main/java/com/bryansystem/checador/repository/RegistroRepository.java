package com.bryansystem.checador.repository;

import com.bryansystem.checador.model.Registro;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RegistroRepository extends JpaRepository<Registro, Long> {
    List<Registro> findByPersonaId(Long personaId);
}
