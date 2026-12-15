# Task Manager API

[![Java](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.2.0-6DB33F?logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![Gradle](https://img.shields.io/badge/Gradle-9.9.3-02303A?logo=gradle&logoColor=white)](https://gradle.org/)

API REST para gerenciamento de tarefas, desenvolvida em Java com Spring Boot e organizada por camadas inspiradas em Arquitetura Hexagonal e Clean Architecture.

O projeto demonstra modelagem de dominio, casos de uso, separacao entre entrada HTTP e aplicacao, validacao de dados, tratamento centralizado de erros e testes automatizados.

> **Estado atual:** persistencia em memoria. Os dados existem apenas durante a execucao da aplicacao.

## Sumario

- [Funcionalidades](#funcionalidades)
- [Tecnologias](#tecnologias)
- [Arquitetura](#arquitetura)
- [Endpoints](#endpoints)
- [Executando localmente](#executando-localmente)
- [Testes](#testes)
- [Documentacao](#documentacao)
- [Exemplos](#exemplos)
- [Evolucao planejada](#evolucao-planejada)

## Funcionalidades

- Criar uma tarefa com titulo e descricao opcional
- Listar todas as tarefas
- Buscar uma tarefa pelo identificador UUID
- Atualizar titulo, descricao ou status
- Excluir uma tarefa
- Validar dados de entrada
- Retornar erros padronizados para recurso inexistente e validacao

### Status disponiveis

| Status | Significado |
|---|---|
| `PENDING` | Tarefa criada e aguardando inicio |
| `IN_PROGRESS` | Tarefa em andamento |
| `COMPLETED` | Tarefa concluida |

## Tecnologias

- Java 21
- Spring Boot 4.2.0
- Spring Web MVC
- Bean Validation
- Lombok
- Gradle 9.9.3
- JUnit 5
- Asciidoctor Gradle Plugin

## Arquitetura

```text
src/main/java/desafio/taskmanager
├── application
│   ├── input
│   ├── output
│   └── casos de uso
├── domain
│   ├── Task
│   ├── TaskId
│   ├── TaskStatus
│   └── TaskRepository
└── infrastructure
    ├── http
    └── repository
```

- **Domain:** entidades e regras independentes do framework.
- **Application:** orquestra operacoes por meio dos casos de uso.
- **Infrastructure:** implementa HTTP, repositorio em memoria e adaptadores externos.
- **Ports:** `TaskRepository` define o contrato utilizado pela aplicacao.

## Endpoints

URL base padrao: `http://localhost:8080`

| Metodo | Rota | Descricao | Resposta |
|---|---|---|---|
| `POST` | `/tasks` | Criar tarefa | `200 OK` |
| `GET` | `/tasks` | Listar tarefas | `200 OK` |
| `GET` | `/tasks/{id}` | Buscar tarefa | `200 OK` |
| `PATCH` | `/tasks/{id}` | Atualizar tarefa | `200 OK` |
| `DELETE` | `/tasks/{id}` | Excluir tarefa | `204 No Content` |

### Modelo de tarefa

```json
{
  "id": "550e8400-e29b-41d4-a716-446655440000",
  "title": "Estudar Spring Boot",
  "description": "Revisar validacao e casos de uso",
  "status": "PENDING"
}
```

### Regras de criacao

| Campo | Tipo | Regra |
|---|---|---|
| `title` | string | Obrigatorio, entre 3 e 100 caracteres |
| `description` | string | Opcional, ate 500 caracteres |

## Executando localmente

### Requisitos

- JDK 21
- Git

Nao e necessario instalar o Gradle manualmente; o projeto inclui o Gradle Wrapper.

### Windows

```powershell
.\gradlew.bat bootRun
```

### Linux ou macOS

```bash
./gradlew bootRun
```

A aplicacao sera iniciada em `http://localhost:8080`.

## Testes

Executar toda a suite:

```bash
./gradlew test
```

No Windows:

```powershell
.\gradlew.bat test
```

O relatorio HTML fica disponivel em `build/reports/tests/test/index.html`.

## Documentacao

Gerar a documentacao tecnica em HTML:

```bash
./gradlew asciidoctor
```

A pagina sera criada em `build/docs/asciidoc/index.html`.

A fonte esta em `src/docs/asciidoc/index.adoc`.

## Exemplos

### Criar uma tarefa

```bash
curl -X POST http://localhost:8080/tasks \
  -H "Content-Type: application/json" \
  -d '{"title":"Estudar Spring Boot","description":"Revisar validacao e casos de uso"}'
```

### Listar tarefas

```bash
curl http://localhost:8080/tasks
```

### Atualizar uma tarefa

```bash
curl -X PATCH http://localhost:8080/tasks/{id} \
  -H "Content-Type: application/json" \
  -d '{"status":"IN_PROGRESS"}'
```

### Excluir uma tarefa

```bash
curl -X DELETE http://localhost:8080/tasks/{id}
```

### Resposta de erro para tarefa inexistente

```text
Task with id 550e8400-e29b-41d4-a716-446655440000 not found
```

### Resposta de erro de validacao

```json
{
  "title": "size must be between 3 and 100"
}
```

## Evolucao planejada

Itens recomendados para transformar este projeto em uma aplicacao completa:

- Persistencia com PostgreSQL e Spring Data JPA
- Migracoes de banco com Flybook ou Liquibase
- Paginacao e ordenacao da listagem
- Filtros por status
- Tratamento padronizado de todos os erros HTTP
- DTOs imutaveis para atualizacoes parciais
- Testes de integracao com MockMvc e banco temporario
- Documentacao OpenAPI/Swagger
- Docker e Docker Compose
- Pipeline de CI com build e testes
- Observabilidade com logs estruturados e health checks
- Implantacao em ambiente cloud

## Build completo

```bash
./gradlew clean build asciidoctor
```
