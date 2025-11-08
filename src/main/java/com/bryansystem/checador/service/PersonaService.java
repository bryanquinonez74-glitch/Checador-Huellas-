package com.bryansystem.checador.service;

import com.bryansystem.checador.model.Persona;
import com.bryansystem.checador.repository.PersonaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PersonaService {
    private final PersonaRepository personaRepo;
    public PersonaService(PersonaRepository personaRepo) {
        this.personaRepo = personaRepo;
    }
    public List<Persona> listarTodos() {
        return personaRepo.findAll();
    }
    public Persona guardar(Persona p) {
        return personaRepo.save(p);
    }
}
