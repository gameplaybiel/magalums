# Desafio back-end Magalu

## O que aprendi nesse desafio?
- Como criar um microserviço com Spring Boot
- Como realizar tasks agendadas com Spring Scheduler
- Como comunicar com o banco de dados MySQL via Docker
- Queries customizadas com Spring Data JPA
- Relacionamento ManyToOne com JoinColumn
- Como efetuar logs com o SLF4J

## Funcionalidades

### Comunicação com o banco e dados:

- Iniciando o projeto Java (Web, Spring Data JPA, MySQL)
- Configurando o MySQL no Docker
- Configurando a comunicacao do Spring Boot com o MySQL

---

### Funcionalidade de solicitação de agendamento de notificação:

- Mapear as entidades (Notification, Channel e Status)
- Criar config de inicialização das tabelas (Channel e Status)
- Criar API de solicitação de agendamento de notificação
- Criar serviço de persistência da solicitação
- Testar o fluxo (api → service → mysql)

---

### Funcionalidade de consultar a situação de agendamento de notificação:

- Criar API de consulta de solicitação de agendamento de notificação
- Criar serviço de consulta
- Testar a API

---

### Funcionalidade de cancelamento de agendamento de notificação:

- Criar API de cancelamento de agendamento de notificação
- Criar serviço de cancelamento
- Testar a API

---

### Rotina de checagem e envio de notificação:

- Criar rotina de checagem via Spring Scheduler
- Testar se a rotina está funcionado
- Criar serviço de consulta de notificações disponíveis para envio
- Criar mock de envio de notificação com logging
- Criar serviço que atualiza o status da notificação
- Testar o fluxo completo (api → agendamento → rotina → envia notificacao → atualiza base)

---
## Referências:
Resolvendo DESAFIO BACKEND da Magalu com Spring Boot, Scheduler e MySQL
Link: https://www.youtube.com/watch?v=af4W9Q4vB1s&t=1723s