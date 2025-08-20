# API de Gerenciamento de Tarefas

Implementação de uma API RESTful para o trabalho de Desenvolvimento Web Back end.

## Aluno
Arnoud Felipe - RU 4831113

## Tecnologias
- Java 17
- Spring Boot 3.x
- MySQL

## Endpoints
- `POST /api/projeto` - Criar tarefa
- `GET /api/projeto` - Listar todas as tarefas
- `GET /api/projeto/{id}` - Buscar tarefa por ID
- `PUT /api/projeto/{id}` - Atualizar tarefa
- `DELETE /api/projeto/{id}` - Remover tarefa

## Como Executar
1. Configure o MySQL em `application.properties`.
2. Execute: `mvn spring-boot:run`.