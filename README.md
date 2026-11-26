# 🔗 Gestão de Incidentes com SLA

Projeto backend desenvolvido em Java e Spring Boot para registrar, acompanhar e resolver incidentes de suporte, com controle de prioridades, prazos de atendimento, responsáveis e histórico de auditoria.

O projeto foi estruturado para representar um cenário real de operações de tecnologia: uma empresa recebe incidentes, distribui o trabalho entre analistas, acompanha o ciclo de vida de cada ocorrência e reage automaticamente quando um prazo de SLA é ultrapassado.

## 🎯 Problema resolvido

Equipes de suporte precisam controlar:

- abertura e classificação de incidentes;
- prioridade e prazo de atendimento;
- distribuição para analistas;
- andamento e encerramento das ocorrências;
- comentários e histórico de decisões;
- identificação de incidentes fora do SLA.

Este projeto demonstra como um sistema Java pode organizar esse fluxo com regras de negócio explícitas, autenticação, persistência e automação de tarefas operacionais.

## 💼 Valor para o negócio

A solução ajuda a reduzir a perda de prazos, melhora a visibilidade da operação e cria rastreabilidade sobre cada ação realizada.

O modelo pode ser aplicado em:

- centrais de suporte;
- operações de infraestrutura;
- atendimento interno de empresas;
- gestão de chamados de clientes;
- áreas de tecnologia e service desk.

O principal objetivo é demonstrar um backend além de um CRUD simples, com regras de domínio, segurança, auditoria e processamento automático.

## 🚀 Funcionalidades

### 🔐 Autenticação e autorização

- Login com JWT.
- Senhas protegidas com BCrypt.
- Perfis `ADMIN`, `ANALYST` e `REQUESTER`.
- Rotas de negócio protegidas com Bearer Token.
- Permissão específica para ações de analistas e administradores.

### 🚨 Gestão de incidentes

- Abertura de incidentes.
- Classificação por prioridade.
- Cálculo automático do prazo de SLA.
- Designação para analistas.
- Atualização controlada de status.
- Comentários registrados no histórico.
- Consulta do histórico completo da ocorrência.

### ⏱️ Controle de SLA

Os prazos são definidos pela prioridade:

| Prioridade | SLA inicial |
|---|---:|
| `LOW` | 72 horas |
| `MEDIUM` | 24 horas |
| `HIGH` | 8 horas |
| `CRITICAL` | 2 horas |

Um processo agendado verifica incidentes abertos ou em atendimento que ultrapassaram o prazo. Quando isso acontece, o sistema registra a violação, aumenta a prioridade e cria um evento de auditoria.

### 🧾 Auditoria

O sistema registra eventos como:

- criação do incidente;
- designação de responsável;
- mudança de status;
- comentários;
- violação de SLA;
- escalonamento automático.

## 🏗️ Estrutura do projeto

```text
gestao-incidentes-sla-java/
├── src/main/java/br/com/incidentes/
│   ├── config/
│   │   ├── DataInitializer.java
│   │   ├── OpenApiConfig.java
│   │   └── SecurityConfig.java
│   ├── domain/
│   │   ├── AppUser.java
│   │   ├── AuditEvent.java
│   │   ├── Incident.java
│   │   ├── IncidentStatus.java
│   │   ├── Priority.java
│   │   └── UserRole.java
│   ├── exception/
│   ├── repository/
│   ├── service/
│   └── web/
├── src/test/
│   ├── domain/
│   ├── service/
│   ├── ApplicationContextTest.java
│   └── ApiIntegrationTest.java
├── .github/workflows/ci.yml
├── Dockerfile
├── docker-compose.yml
├── pom.xml
└── README.md
```

## ⚙️ Stack utilizada

- Java 17
- Spring Boot 3
- Spring Web
- Spring Validation
- Spring Data JPA e Hibernate
- Spring Security
- JWT com OAuth2 Resource Server
- BCrypt
- H2 para desenvolvimento
- PostgreSQL preparado para evolução
- JUnit 5
- Mockito
- MockMvc
- Swagger/OpenAPI 3
- Maven
- Docker
- GitHub Actions

## ▶️ Como executar

Entre na pasta do projeto pelo PowerShell:

```powershell
cd "$env:USERPROFILE\OneDrive\Desktop\gestao-incidentes-sla-java"
```

Configure o Java e execute os testes:

```powershell
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-17.0.21.10002-hotspot"
& "$env:USERPROFILE\Tools\apache-maven-3.10.2\bin\mvn.cmd" clean test
```

Inicie a aplicação:

```powershell
& "$env:USERPROFILE\Tools\apache-maven-3.10.2\bin\mvn.cmd" spring-boot:run
```

A aplicação inicia em:

```text
http://localhost:8081
```

Documentação Swagger:

```text
http://localhost:8081/swagger-ui.html
```

Console H2:

```text
http://localhost:8081/h2-console
```

## 👤 Usuários locais

O projeto cria usuários de demonstração ao iniciar:

```text
Administrador: admin@incidentes.local / admin123
Analista:      analista@incidentes.local / analista123
Solicitante:   solicitante@incidentes.local / solicitante123
```

Essas credenciais existem somente para o ambiente local. Em produção, os usuários e os segredos devem ser administrados por uma configuração segura.

## 📌 Endpoints principais

| Método | Endpoint | Objetivo |
|---|---|---|
| `POST` | `/api/auth/login` | Autenticar usuário |
| `POST` | `/api/incidents` | Abrir incidente |
| `GET` | `/api/incidents` | Listar incidentes |
| `GET` | `/api/incidents/{id}` | Consultar incidente |
| `PATCH` | `/api/incidents/{id}/assignee` | Designar analista |
| `PATCH` | `/api/incidents/{id}/status` | Alterar status |
| `POST` | `/api/incidents/{id}/comments` | Registrar comentário |
| `GET` | `/api/incidents/{id}/audit` | Consultar auditoria |

## 🔄 Fluxo geral

```text
Usuário
   ↓
Login e token JWT
   ↓
Abertura do incidente
   ↓
Cálculo do SLA pela prioridade
   ↓
Designação para analista
   ↓
Atualização de status e comentários
   ↓
Monitoramento automático do prazo
   ↓
Escalonamento e auditoria
```

## 🔐 Segurança

O projeto utiliza:

- autenticação JWT;
- Bearer Token;
- BCrypt para senhas;
- controle de acesso por perfil;
- validação de dados recebidos;
- tratamento global de exceções;
- separação da chave JWT em configuração externa para produção.

A chave presente no `application.yml` serve apenas para desenvolvimento local. Em um ambiente real, ela deve ser fornecida por variável de ambiente ou secret manager.

## 🧪 Testes e qualidade

O projeto possui 9 testes automatizados:

- testes das regras de transição de incidentes;
- teste de escalonamento de prioridade;
- testes unitários do serviço;
- teste de subida do contexto Spring Boot;
- teste de autenticação com MockMvc;
- teste de proteção de rota com MockMvc.

Execute com:

```powershell
& "$env:USERPROFILE\Tools\apache-maven-3.10.2\bin\mvn.cmd" clean test
```

O workflow do GitHub Actions executa automaticamente o build e os testes a cada push ou pull request.

## 🐳 Docker

Gere o arquivo JAR:

```powershell
& "$env:USERPROFILE\Tools\apache-maven-3.10.2\bin\mvn.cmd" clean package -DskipTests
```

Suba a aplicação:

```powershell
docker compose up --build
```

## 🧠 O que este projeto demonstra

Este projeto demonstra experiência prática em:

- desenvolvimento backend com Java;
- construção de APIs REST;
- modelagem de domínio;
- implementação de regras de negócio;
- controle de ciclo de vida de entidades;
- autenticação e autorização;
- persistência com JPA;
- processamento agendado;
- auditoria de operações;
- testes unitários e de integração;
- documentação de API;
- containerização;
- integração contínua.

## 📈 Possibilidades de evolução

- PostgreSQL em produção.
- Dashboard com indicadores de SLA.
- Notificações por e-mail ou mensageria.
- Filas para processamento assíncrono.
- Filtros por equipe, prioridade e período.
- Observabilidade com métricas e tracing.
- Versionamento da API.
- Rate limiting.
- Deploy em cloud.
- Integração com ferramentas de atendimento.

## 🎯 Objetivo do projeto

Demonstrar a construção de um sistema Java completo, organizado e orientado a problemas reais de negócio, conectando autenticação, regras de domínio, persistência, automação, auditoria e testes em uma única solução backend.
