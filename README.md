# Booking Page - API de Agendamento 📅

Uma API RESTful desenvolvida para gerenciar o agendamento de consultas psicológicas. O sistema permite o cadastro de pacientes e psicólogos, 
além do controle completo do ciclo de vida das consultas (agendamento, cancelamento e conclusão), garantindo a consistência dos dados e a integridade dos relacionamentos.

## 🛠️ Tecnologias e Ferramentas

Este projeto foi construído utilizando o ecossistema Java moderno, focando em performance, segurança e boas práticas de Engenharia de Software:

* **Linguagem:** Java 17
* **Framework:** Spring Boot 4.0.5
* **Persistência de Dados:** Spring Data JPA / Hibernate
* **Segurança:** Spring Security
* **Banco de Dados:** MySQL
* **Gerenciamento de Dependências:** Maven

## ⚙️ Arquitetura e Boas Práticas

O desenvolvimento foi guiado por padrões de mercado para garantir um código limpo, testável e de fácil manutenção:
* **Padrões de Projeto & Orientação a Objetos:**
* **Mapeamento Objeto-Relacional (ORM):** Gestão eficiente do ciclo de vida das entidades (Transient/Persistent) e relacionamentos no banco de dados.

## 🚀 Funcionalidades

* **Gestão de Pacientes:** Criação, listagem e atualização de dados dos pacientes.
* **Gestão de Psicólogos:** Cadastro e administração do perfil dos profissionais.
* **Agendamento de Consultas:** Criação de vínculos entre Pacientes e Psicólogos com validação de existência no banco de dados, definição de datas, horários e status da consulta (ex: `AGENDADO`).

## 💻 Como executar o projeto localmente

### Pré-requisitos
* Java 17 instalado
* Maven instalado
* MySQL Server rodando na sua máquina (porta padrão `3306`)

### Passo a passo

1. **Clone o repositório:**
   ```bash
   git clone [https://github.com/seu-usuario/booking-page.git](https://github.com/seu-usuario/booking-page.git)
