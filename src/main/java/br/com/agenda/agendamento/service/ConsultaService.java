package br.com.agenda.agendamento.service;

import br.com.agenda.agendamento.enums.StatusConsulta;
import br.com.agenda.agendamento.model.Consulta;
import br.com.agenda.agendamento.model.Paciente;
import br.com.agenda.agendamento.model.Psicologo;
import br.com.agenda.agendamento.repository.ConsultaRepository;
import br.com.agenda.agendamento.repository.PacienteRepository;
import br.com.agenda.agendamento.repository.PsicologoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

//Aqui é somente a camada de serviço, onde estão as regras de negócio
@Service
public class ConsultaService {
    @Autowired
    private ConsultaRepository consultaRepository;

    @Autowired
    private PacienteRepository pacienteRepository;

    @Autowired
    private PsicologoRepository psicologoRepository;

    public Consulta agendarConsulta(Consulta novaConsulta) {

        Paciente pacienteReal = pacienteRepository.findById(novaConsulta.getPaciente().getId()).orElseThrow(()
                -> new RuntimeException("Paciente não encontrado no banco de dados."));

        Psicologo psicologoReal = psicologoRepository.findById(novaConsulta.getPsicologo().getId()).orElseThrow(()
                -> new RuntimeException("Psicólogo não encontrado no banco de dados."));

        novaConsulta.setPaciente(pacienteReal);
        novaConsulta.setPsicologo(psicologoReal);

        return consultaRepository.save(novaConsulta);

    }

    public Consulta cancelarConsulta(Long idConsulta) {
        Consulta consultaEncontrada = consultaRepository.findById(idConsulta).orElseThrow(() -> new RuntimeException(
                "Consulta não encontrada no banco de dados!"));
        consultaEncontrada.setStatus(StatusConsulta.CANCELADO);

        return consultaRepository.save(consultaEncontrada);
    }

    public List<Consulta> listarDisponiveis() {
        return consultaRepository.findByStatus(StatusConsulta.DISPONIVEL);
    }

    public List<Consulta> listarTodos(){
        return consultaRepository.findAll();
    }

}
