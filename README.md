# EventChain

API REST para **gestão de eventos tech** (eventos, participantes e palestrantes), desenvolvida com **Java 17+**, **Spring Boot 3.x**, **Spring Data JPA**, **Bean Validation** e **H2** em memória para desenvolvimento.

## Objetivos

- Expor operações **CRUD** para as entidades **Evento**, **Participante** e **Palestrante**.
- Modelar relacionamento **N para N**: um evento agrega vários participantes e vários palestrantes (tabelas de junção `evento_participante` e `evento_palestrante`).
- Aplicar **DTOs** na entrada e saída, **validações** declarativas e **validação customizada de CPF** (`@CpfValido`).
- Oferecer **endpoints de busca com filtros**, **paginação e ordenação** em todas as listagens e **projeções** para resumo de eventos (nome e data).
- Centralizar erros com **`@RestControllerAdvice`** (classe em `config`, junto com outras configurações do Spring).

> **Atenção (entrega acadêmica):** envie **tema** e **nome do projeto** ao professor no **Teams** para validação antes da implementação final, conforme orientação da disciplina (risco de perda de pontos se omitido).

## Como executar

Requisitos: **JDK 17+** e **Maven 3.9+**.

```bash
mvn spring-boot:run
```

A API sobe em `http://localhost:8080`.

- Console H2 (somente desenvolvimento): `http://localhost:8080/h2-console`  
  - JDBC URL: `jdbc:h2:mem:eventchain`  
  - Usuário: `sa` / senha em branco (padrão do `application.yml`)

O arquivo `src/main/resources/data.sql` **popula** participantes, palestrantes, um evento de exemplo e os vínculos.

## Uso da API

Os controladores expõem os recursos diretamente na raiz da aplicação:

- **`/eventos`** — CRUD e buscas de eventos  
- **`/participantes`** — CRUD e buscas de participantes  
- **`/palestrantes`** — CRUD e buscas de palestrantes  

Exemplo de URL completa: `http://localhost:8080/eventos?page=0&size=10`.

### Paginação e ordenação

Em **todos** os `GET` que retornam listas, use query params padrão do Spring Data:

- `page` (base 0), `size`, `sort` — exemplo: `?page=0&size=10&sort=nome,asc`

O corpo de resposta usa o envelope `PageDto` com campos: `content`, `page`, `size`, `totalElements`, `totalPages`, `first`, `last`.

### Recursos principais

| Recurso | Caminho | Observação |
|--------|---------|------------|
| Eventos | `GET/POST/PUT/DELETE /eventos` | CRUD; `POST`/`PUT` aceitam `participanteIds` e `palestranteIds` opcionais |
| Participantes | `GET/POST/PUT/DELETE /participantes` | CRUD; CPF apenas dígitos após persistência |
| Palestrantes | `GET/POST/PUT/DELETE /palestrantes` | CRUD |

### Buscas com filtro (exemplos)

| Descrição | Método e caminho |
|-----------|------------------|
| Eventos entre duas datas | `GET /eventos/busca/intervalo?inicio=...&fim=...` |
| Eventos por trecho do local | `GET /eventos/busca/local?trecho=...` |
| Eventos por trecho do nome | `GET /eventos/busca/nome?trecho=...` |
| Resumo de eventos (projeção) | `GET /eventos/resumo` |
| Resumo filtrado por nome | `GET /eventos/resumo/busca/nome?trecho=...` |
| Participantes por nome | `GET /participantes/busca/nome?trecho=...` |
| Participantes por email | `GET /participantes/busca/email?trecho=...` |
| Participantes de um evento | `GET /participantes/busca/evento/{eventoId}` |
| Palestrantes por especialidade | `GET /palestrantes/busca/especialidade?trecho=...` |
| Palestrantes por nome | `GET /palestrantes/busca/nome?trecho=...` |
| Palestrantes de um evento | `GET /palestrantes/busca/evento/{eventoId}` |

Datas em JSON/ISO: `yyyy-MM-dd'T'HH:mm:ss` (ex.: `2026-06-15T09:00:00`).

### Erros

Respostas de erro seguem um JSON com `timestamp`, `status`, `error`, `message` e, em falhas de validação de corpo, `fieldErrors` por campo.

## Arquivo de exemplos para correção

Na raiz do repositório: **`requisicoes-api.json`** — exemplos de URLs e corpos JSON para importação em clientes HTTP ou documentação.

## Testes

```bash
mvn test
```

Inclui testes da validação customizada de CPF.

## Estrutura de pacotes

Organização próxima do que costuma aparecer em curso de Spring + JPA:

| Pacote | Conteúdo |
|--------|----------|
| `entity` | Entidades JPA (`Evento`, `Participante`, `Palestrante`) |
| `repository` | Interfaces Spring Data (a projeção de resumo de evento fica como interface interna em `EventoRepository`) |
| `service` | Regras de negócio e conversão entidade ↔ DTO (métodos privados na própria service) |
| `controller` | REST e validação de entrada |
| `dto` | Classes de transferência de dados (um único pacote, sem subpastas por recurso) |
| `validation` | Anotação e validador customizados de CPF (Bean Validation) |
| `config` | `@Configuration`, tratamento global de exceções e exceção de “não encontrado” |

Camada de **service** e **DTOs** costumam ser exigidas em trabalhos de API REST mesmo quando o conteúdo da disciplina enfatiza Spring Data JPA e Bean Validation; a ideia aqui foi **poucos pacotes** e conversão entidade → DTO **dentro da própria service** (sem pacote `mapper`), o que é fácil de justificar na apresentação.
