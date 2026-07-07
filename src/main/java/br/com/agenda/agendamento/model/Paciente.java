package br.com.agenda.agendamento.model;


import jakarta.persistence.*;

@Entity // diz ao hibernate que isso é uma entidade que deve ser salva no banco de dados
@Table(name = "paciente")//nomeia a tabela no banco de dados
public class Paciente {

    @Id//informa qual das variáveis é o identificador único daquela ficha
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    //Tipos primitivos não podem ser nulos;
    // O objeto Long pode começar valendo null.
    private Long id;

    private String nome;
    private String telefone;
    private String email;

    //construtor vazio obrigatorio para o JPA/Hibernate
    public Paciente() {

    }

    //Getters e Setters para o java ler e modificar as variáveis
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

