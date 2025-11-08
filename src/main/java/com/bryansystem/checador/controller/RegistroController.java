package com.bryansystem.checador.controller;

import com.bryansystem.checador.model.Registro;
import com.bryansystem.checador.service.RegistroService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/registros")
public class RegistroController {
    private final RegistroService registroService;
    public RegistroController(RegistroService registroService) {
        this.registroService = registroService;
    }

    @GetMapping("/{personaId}")
    public List<Registro> listarPorPersona(@PathVariable Long personaId) {
        return registroService.listarPorPersona(personaId);
    }

    @PostMapping
    public Registro registrar(@RequestBody Registro r) {
        return registroService.registrar(r);
    }
}
