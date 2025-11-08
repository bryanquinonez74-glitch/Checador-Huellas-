package com.bryansystem.checador.repository;

import com.bryansystem.checador.model.Persona;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonaRepository extends JpaRepository<Persona, Long> {}
