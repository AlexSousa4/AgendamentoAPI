package br.com.agenda.agendamento;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public String dizerOla() {
        return "ta rodando";
    }

    @GetMapping("/pag2")
    public String queronemSabe() {
        return "pagina dois";
    }
}
