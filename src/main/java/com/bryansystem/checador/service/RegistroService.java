package com.bryansystem.checador.service;

import com.bryansystem.checador.model.Registro;
import com.bryansystem.checador.repository.RegistroRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class RegistroService {
    private final RegistroRepository registroRepo;
    public RegistroService(RegistroRepository registroRepo) {
        this.registroRepo = registroRepo;
    }
    public Registro registrar(Registro r) {
        r.setFechaHora(LocalDateTime.now());
        return registroRepo.save(r);
    }
    public List<Registro> listarPorPersona(Long personaId) {
        return registroRepo.findByPersonaId(personaId);
    }
}
