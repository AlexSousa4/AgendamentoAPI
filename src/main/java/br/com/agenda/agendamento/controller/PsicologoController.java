package br.com.agenda.agendamento.controller;


import br.com.agenda.agendamento.model.Psicologo;
import br.com.agenda.agendamento.repository.PacienteRepository;
import br.com.agenda.agendamento.repository.PsicologoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/psicologo")
public class PsicologoController {
    @Autowired
    private PsicologoRepository repository;

    @PostMapping
    public Psicologo cadastrarPsicologo(@RequestBody Psicologo novoPsicologo) {
        return repository.save(novoPsicologo);
    }

    @GetMapping
    public List<Psicologo> listarTodos() {
        return repository.findAll();
    }
}
