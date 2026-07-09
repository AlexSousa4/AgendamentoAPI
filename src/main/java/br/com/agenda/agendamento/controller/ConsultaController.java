package br.com.agenda.agendamento.controller;

import br.com.agenda.agendamento.model.Consulta;
import br.com.agenda.agendamento.service.ConsultaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


//recebe os metodos HTTP
@RestController
@RequestMapping("/consulta")
@CrossOrigin(origins = "+")
public class ConsultaController {

    @Autowired
    private ConsultaService consultaService;

    @PostMapping
    public Consulta cadastrarConsulta(@RequestBody Consulta novaConsulta) {
        return consultaService.agendarConsulta(novaConsulta);
    }

    @PatchMapping("/{id}/cancelar")
    public Consulta cancelarConsulta(@PathVariable Long id){
        return consultaService.cancelarConsulta(id);
    }

    @GetMapping
    public List<Consulta> listarTudo(){
        return consultaService.listarTodos();
    }

    @GetMapping("/disponivel")
    public List<Consulta> listarHorariosLivres(){
        return consultaService.listarDisponiveis();
    }
}
