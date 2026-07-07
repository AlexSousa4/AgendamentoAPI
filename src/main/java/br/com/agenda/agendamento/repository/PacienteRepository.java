package br.com.agenda.agendamento.repository;

import br.com.agenda.agendamento.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

                                            //diz ao spring para lidar com a ficha pacientes e que o ID é tipo Long
public interface PacienteRepository extends JpaRepository<Paciente, Long> {
}
