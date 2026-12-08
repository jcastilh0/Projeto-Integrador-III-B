# Task Manager

O **Task Manager** é uma aplicação web desenvolvida para organizar projetos, usuários e tarefas em equipe. O sistema permite criar projetos, adicionar participantes, atribuir atividades e acompanhar o andamento do trabalho por meio de um painel Kanban e calendários.

Este projeto foi desenvolvido para a disciplina **Projeto Integrador III-B da PUC Goiás**.

---

## 🚀 Funcionalidades

- Cadastro e autenticação de usuários
- Controle de acesso com perfis de usuário
- Gerenciamento de projetos
- Associação de membros aos projetos
- Cadastro e edição de tarefas
- Atribuição de responsáveis
- Atualização do status das tarefas
- Visualização das tarefas em painel Kanban
- Calendário de projetos e tarefas
- Dashboard com visão geral das informações

---

## 🏗️ Arquitetura

O projeto utiliza uma arquitetura cliente-servidor:

```text
Projeto-Integrador-III-B/
├── back/task-manager-project/    # API REST em Java e Spring Boot
└── front/task-manager-front/     # Interface web em React
```

O frontend envia requisições HTTP para o backend. O backend valida as operações, aplica autenticação e segurança, e realiza a persistência das informações no banco de dados por meio do JPA/Hibernate.

---

## 🛠️ Tecnologias

### Frontend

- React.js
- JavaScript
- HTML e CSS/SCSS
- React Router
- Axios e Fetch API

### Backend

- Java 17
- Spring Boot
- Spring Security
- JWT
- Spring Data JPA/Hibernate
- Maven

### Banco de dados

- H2 Database para testes e execução local
- PostgreSQL como opção para ambiente externo

---

## 🔐 Segurança

A aplicação utiliza autenticação baseada em token JWT. Após o login, o token é armazenado no navegador e enviado nas requisições protegidas da API.

As rotas administrativas também verificam o perfil do usuário autenticado antes de permitir o acesso às funcionalidades.

---

## ⚙️ Como executar o projeto

### Pré-requisitos

- Java 17 ou superior
- Node.js e npm
- Maven Wrapper incluído no projeto

### 1. Iniciar o backend

```powershell
cd back/task-manager-project

$env:JAVA_HOME="C:\Program Files\Java\jdk-17.0.17+10"
$env:SPRING_PROFILES_ACTIVE="local"

.\mvnw.cmd spring-boot:run
```

O backend será iniciado em:

```text
http://localhost:8080
```

### 2. Iniciar o frontend

Em outro terminal:

```powershell
cd front/task-manager-front
npm install
npm start
```

A interface estará disponível em:

```text
http://localhost:3000
```

### 3. Usuário administrador local

Caso o banco local ainda não possua usuários cadastrados:

```text
Usuário: admin
Senha: sua-senha
```

---

## 🧪 Testes

Para executar os testes do backend:

```powershell
cd back/task-manager-project
.\mvnw.cmd clean test
```

Os testes utilizam uma configuração H2 em memória, não dependendo do PostgreSQL.

---

## 💾 Banco de dados local

Em ambiente local, o projeto utiliza o banco H2 persistido em arquivo:

```text
back/task-manager-project/data/task-manager.mv.db
```

O console do H2 pode ser acessado durante a execução da aplicação em:

```text
http://localhost:8080/h2-console
```

Configuração de conexão:

```text
JDBC URL: jdbc:h2:file:./data/task-manager
Usuário: sa
Senha: vazia
```

---

## 👩‍💻 Autoria

Projeto desenvolvido individualmente por **Júlia Castilho** para o Projeto Integrador III-B da PUC Goiás.

- GitHub: [jcastilh0](https://github.com/jcastilh0)

---

## 📚 Objetivo acadêmico

O objetivo do projeto é aplicar na prática conceitos de desenvolvimento web, arquitetura cliente-servidor, APIs REST, segurança, autenticação, persistência de dados e controle de versão em uma solução voltada à organização de tarefas e projetos.
