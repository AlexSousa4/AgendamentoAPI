package br.com.agenda.agendamento.repository;

import br.com.agenda.agendamento.model.Psicologo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PsicologoRepository extends JpaRepository<Psicologo, Long> {
}
