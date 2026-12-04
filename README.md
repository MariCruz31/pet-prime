# 🐾 Pet Prime — Sistema de Agendamento de Banho e Tosa

Sistema web desenvolvido para facilitar o agendamento de serviços de banho e tosa em pet shops, permitindo que o tutor realize sua reserva sem necessidade de login.

## Tecnologias utilizadas

**Frontend**

- Angular 22
- TypeScript
- HTML5
- SCSS
- Angular HttpClient

**Backend**

- Java 21
- Spring Boot 4.1.2
- Spring Data JPA / Hibernate
- Bean Validation
- Maven Wrapper

**Banco de dados**

- H2 Database
- DBeaver (opcional, para consultar os dados)

**Ferramentas**

- Visual Studio Code
- Git e GitHub

## Funcionalidades

- Cadastro de tutor e pet.
- Validação dos campos obrigatórios.
- Agendamento de banho simples, banho para pele sensível e tosa.
- Seleção de cortesias.
- Campo de observações para cuidados especiais.
- Consulta de horários disponíveis.
- Bloqueio de horários ocupados.
- Tratamento de exceções e conflitos de agendamento.
- Confirmação com número da reserva.

## Pré-requisitos

- JDK 21 ou superior compatível.
- Node.js e npm compatíveis com Angular 22.
- Git.

## Como executar o projeto

### 1. Clonar o repositório

```bash
git clone https://github.com/MariCruz31/pet-prime.git
cd pet-prime
```

### 2. Executar o backend

Abra um terminal na pasta do projeto:

```bash
cd backend
```

No Windows (PowerShell):

```powershell
.\mvnw.cmd spring-boot:run
```

O Spring Boot será iniciado em `http://localhost:8080`.

### 3. Executar o frontend

Abra outro terminal na pasta principal do projeto:

```bash
cd frontend
npm install
npm start
```

Acesse a aplicação em:

**http://localhost:4200**

## Banco de dados

O projeto utiliza o H2 com persistência em arquivo.

A configuração está no arquivo:

`backend/src/main/resources/application.properties`

Ao iniciar o backend na pasta `backend`, o banco é criado automaticamente, se ainda não existir.

Arquivo local:

`backend/data/petprime.mv.db`

Não é necessário instalar o DBeaver para executar a aplicação.

## Comunicação entre frontend e backend

O Angular utiliza o `HttpClient` para realizar requisições HTTP ao Spring Boot.

| Método | Endpoint                                     | Função                         |
| ------ | -------------------------------------------- | ------------------------------ |
| GET    | `/api/agendamentos/horarios?data=AAAA-MM-DD` | Consultar horários disponíveis |
| POST   | `/api/agendamentos`                          | Confirmar um agendamento       |

**Fluxo de comunicação:**

Angular → Controller → Service → Repository → H2 → Angular

## Regras de negócio

- Funcionamento de segunda-feira a sábado.
- Horários disponíveis: 08h, 09h, 10h, 11h, 13h, 14h, 15h e 16h.
- Duração de uma hora por agendamento.
- Domingos indisponíveis.
- Não são permitidas duas reservas na mesma data e horário.
- Conflitos de agendamento são tratados com resposta HTTP 409.

## Arquitetura

O backend está organizado em camadas: Controller, Service, Repository, Entity, DTO, Validation e Exception.

O projeto aplica conceitos de orientação a objetos, incluindo herança, polimorfismo, classes abstratas, interfaces, coleções e tratamento de exceções.

## Desenvolvimento

Projeto acadêmico desenvolvido em dupla para aplicação prática de conceitos de programação orientada a objetos e desenvolvimento full stack.
