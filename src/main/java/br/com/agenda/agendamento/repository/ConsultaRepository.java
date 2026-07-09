package br.com.agenda.agendamento.repository;

import br.com.agenda.agendamento.enums.StatusConsulta;
import br.com.agenda.agendamento.model.Consulta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ConsultaRepository extends JpaRepository<Consulta, Long> {

    List<Consulta> findByStatus(StatusConsulta status);
}
