package br.com.agenda.agendamento.controller;


import br.com.agenda.agendamento.model.Paciente;
import br.com.agenda.agendamento.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/paciente")
public class PacienteController {

    @Autowired
    private PacienteRepository repository;

    @PostMapping
    public Paciente cadastrarPaciente(@RequestBody Paciente novoPaciente) {
        return repository.save(novoPaciente);
    }

    @GetMapping
    public List<Paciente> listarTodos() {
        return repository.findAll();
    }
}
