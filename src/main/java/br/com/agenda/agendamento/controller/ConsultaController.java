package br.com.agenda.agendamento.controller;

import br.com.agenda.agendamento.model.Consulta;
import br.com.agenda.agendamento.model.Paciente;
import br.com.agenda.agendamento.model.Psicologo;
import br.com.agenda.agendamento.repository.ConsultaRepository;
import br.com.agenda.agendamento.repository.PacienteRepository;
import br.com.agenda.agendamento.repository.PsicologoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/consulta")
public class ConsultaController {
    @Autowired
    private ConsultaRepository repository;

    @Autowired
    private PacienteRepository pacienteRepository;

    @Autowired
    private PsicologoRepository psicologoRepository;

    @PostMapping
    public Consulta criarConsulta(@RequestBody Consulta novaConsulta) {
        if (novaConsulta.getPaciente() == null || novaConsulta.getPaciente().getId() == null) {
            throw new RuntimeException("Você precisa informar o paciente");
        }

        Paciente pacienteReal = pacienteRepository.findById(novaConsulta.getPaciente().getId()).orElseThrow(() ->
                new RuntimeException("Paciente não encontrado no banco de dados."));

        Psicologo psicologoReal = psicologoRepository.findById(novaConsulta.getPaciente().getId()).orElseThrow(() ->
                new RuntimeException("Psicólogo não encontrado no banco de dados."));

        novaConsulta.setPaciente(pacienteReal);
        novaConsulta.setPsicologo(psicologoReal);

        return repository.save(novaConsulta);

    }

    @GetMapping
    public List<Consulta> listarTodos() {
        return repository.findAll();
    }
}
