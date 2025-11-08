package com.bryansystem.checador.controller;

import com.bryansystem.checador.model.Persona;
import com.bryansystem.checador.service.PersonaService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/personas")
public class PersonaController {
    private final PersonaService personaService;
    public PersonaController(PersonaService personaService) {
        this.personaService = personaService;
    }

    @GetMapping
    public List<Persona> listar() {
        return personaService.listarTodos();
    }

    @PostMapping
    public Persona crear(@RequestBody Persona p) {
        return personaService.guardar(p);
    }
}
