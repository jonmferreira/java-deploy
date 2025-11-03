# Plataforma de Agendamentos para Barbearia

Aplicação modular construída com Spring Boot e princípios de arquitetura limpa para gerenciar os agendamentos de uma barbearia. O projeto é organizado em módulos independentes que separam regras de negócio, casos de uso e integrações externas, o que facilita a manutenção e a evolução da solução.

## Arquitetura

Os módulos Maven são agregados pelo `pom` raiz (`barbershop-platform`). Cada diretório representa um módulo com responsabilidades bem definidas:

- **shared-kernel** – contratos compartilhados (eventos de domínio, abstrações de tempo).
- **booking-domain** – entidades, agregados e regras de negócio do agendamento.
- **booking-application** – casos de uso, serviços de aplicação e orquestração.
- **persistence-infra** – repositórios JPA e gerenciamento de tokens de confirmação.
- **notification-infra** – integrações com WebSocket/STOMP e *stub* de notificações WhatsApp.
- **scheduler-infra** – job agendado para disparo de lembretes diários.
- **booking-api** – API REST/WebSocket exposta ao cliente final.

## Pré-requisitos

- Java 17 ou superior
- Maven 3.9 ou superior
- Docker e Docker Compose (opcional, apenas para execução containerizada)

## Execução com Maven

Para iniciar a aplicação localmente utilizando Maven, execute a partir da raiz do projeto:

```bash
mvn -pl booking-api -am spring-boot:run
```

A API ficará disponível em `http://localhost:8080`.

### Principais endpoints

- `POST /appointments` – cria um novo agendamento.
- `POST /appointments/{id}/confirm?token=...` – confirma a presença.
- WebSocket STOMP exposto em `/ws` com tópico `/topic/appointments` para acompanhar agendamentos em tempo real.

O projeto utiliza um banco de dados H2 em memória com dados seed de exemplo.

## Execução com Docker Compose

A pilha containerizada utiliza uma imagem baseada em Java 17. O Docker Compose compila o projeto, gera o artefato e sobe a API automaticamente.

```bash
docker compose up --build
```

Após o *build* inicial, a aplicação ficará acessível em `http://localhost:8080`. Para encerrar, utilize `docker compose down`.

## Qualidade de código

O repositório conta com uma *pipeline* do GitHub Actions que executa *build* e *lint* em *pull requests* para a branch `main`. Quando somente arquivos de documentação (como `README.md`) ou itens de configuração em `.github/` são alterados, a etapa de *build* é automaticamente ignorada para agilizar o feedback.

## Testes

Os testes podem ser executados com:

```bash
mvn -pl booking-api -am test
```

Esse comando garante a compilação de todos os módulos necessários e roda os testes JUnit disponíveis.

## Contribuição

1. Faça um *fork* do repositório.
2. Abra uma *branch* de feature a partir de `main`.
3. Realize as alterações e garanta que os pipelines sejam aprovados.
4. Abra um *pull request* descrevendo as mudanças.

Sinta-se à vontade para abrir *issues* com dúvidas, sugestões ou melhorias.
