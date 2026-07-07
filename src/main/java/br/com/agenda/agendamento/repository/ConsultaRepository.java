package br.com.agenda.agendamento.repository;

import br.com.agenda.agendamento.model.Consulta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsultaRepository extends JpaRepository<Consulta, Long> {
}
