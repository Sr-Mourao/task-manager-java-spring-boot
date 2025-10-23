# 📋 Task Manager

Um sistema de gerenciamento de tarefas desenvolvido com **Spring Boot**, utilizando **Spring Data JPA** para manipulação dos dados e seguindo os padrões **REST** para a API.

## 🚀 Tecnologias Utilizadas

- **Java 21** - Linguagem de programação
- **Spring Boot 3.5.6** - Framework para desenvolvimento de aplicações Java
- **Spring Data JPA** - Para persistência e manipulação de dados
- **MySQL 8.0** - Sistema de gerenciamento de banco de dados
- **Hibernate** - ORM (Object-Relational Mapping)
- **Maven** - Gerenciador de dependências e build

## 📁 Estrutura do Projeto

```
task-manager/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/mourao/task_manager/
│   │   │       ├── TaskManagerApplication.java
│   │   │       ├── controller/
│   │   │       │   └── TaskController.java
│   │   │       ├── model/
│   │   │       │   └── TaskEntity.java
│   │   │       ├── repository/
│   │   │       │   └── TaskRepository.java
│   │   │       └── service/
│   │   │           └── TaskService.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
└── README.md
```

## 🎯 Funcionalidades

- ✅ **Criar tarefa** - Adicionar nova tarefa ao sistema
- ✅ **Listar tarefas** - Visualizar todas as tarefas cadastradas
- ✅ **Buscar tarefa** - Encontrar tarefa específica por ID
- ✅ **Atualizar tarefa** - Modificar informações de uma tarefa existente
- ✅ **Deletar tarefa** - Remover tarefa do sistema

## 🗄️ Modelo de Dados

### TaskEntity

| Campo         | Tipo   | Descrição                             |
| ------------- | ------ | ------------------------------------- |
| `id`          | Long   | Identificador único (auto-incremento) |
| `nome`        | String | Nome da tarefa                        |
| `descricao`   | String | Descrição detalhada da tarefa         |
| `dataEntrega` | String | Data de entrega da tarefa             |
| `responsavel` | String | Nome do responsável pela tarefa       |

## 🛠️ Pré-requisitos

Antes de executar o projeto, certifique-se de ter instalado:

- **Java 21** ou superior
- **MySQL 8.0** ou superior
- **Maven 3.6** ou superior (ou use o wrapper incluído)

## ⚙️ Configuração do Ambiente

### 1. Configuração do Banco de Dados

```sql
-- Criar o banco de dados
CREATE DATABASE task_manager;

-- Configurar usuário (opcional)
ALTER USER 'root'@'localhost' IDENTIFIED BY '123456';
FLUSH PRIVILEGES;
```

### 2. Configuração da Aplicação

As configurações estão no arquivo `src/main/resources/application.properties`:

```properties
spring.application.name=task-manager
server.port=8081

# Configuração do MySQL
spring.datasource.url=jdbc:mysql://localhost:3306/task_manager
spring.datasource.username=root
spring.datasource.password=123456
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# Configuração do JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

## 🚀 Como Executar

### 1. Clone o repositório

```bash
git clone <url-do-repositorio>
cd task-manager
```

### 2. Configure o JAVA_HOME

```bash
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
```

### 3. Execute a aplicação

```bash
# Usando Maven Wrapper (recomendado)
./mvnw spring-boot:run

# Ou usando Maven instalado
mvn spring-boot:run
```

### 4. Acesse a aplicação

A aplicação estará disponível em: **http://localhost:8081**

## 📚 API REST Endpoints

### Base URL: `http://localhost:8081`

| Método   | Endpoint             | Descrição                 | Body           |
| -------- | -------------------- | ------------------------- | -------------- |
| `GET`    | `/tasks`             | Lista todas as tarefas    | -              |
| `GET`    | `/tasks/{id}`        | Busca tarefa por ID       | -              |
| `POST`   | `/tasks`             | Cria nova tarefa          | JSON da tarefa |
| `PUT`    | `/tasks/{id}`        | Atualiza tarefa existente | JSON da tarefa |
| `DELETE` | `/tasks/{id}`        | Remove tarefa             | -              |
| `GET`    | `/tasks/{id}/exists` | Verifica se tarefa existe | -              |

### 📝 Exemplos de Uso

#### Criar uma nova tarefa

```bash
curl -X POST http://localhost:8081/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Estudar Spring Boot",
    "descricao": "Aprender conceitos básicos do framework",
    "dataEntrega": "2024-12-01",
    "responsavel": "João Silva"
  }'
```

#### Listar todas as tarefas

```bash
curl http://localhost:8081/tasks
```

#### Buscar tarefa por ID

```bash
curl http://localhost:8081/tasks/1
```

#### Atualizar uma tarefa

```bash
curl -X PUT http://localhost:8081/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Estudar Spring Boot Avançado",
    "descricao": "Conceitos avançados do framework",
    "dataEntrega": "2024-12-15",
    "responsavel": "João Silva"
  }'
```

#### Deletar uma tarefa

```bash
curl -X DELETE http://localhost:8081/tasks/1
```

## 🏗️ Arquitetura

O projeto segue o padrão **MVC (Model-View-Controller)** e **Clean Architecture**:

- **Controller** (`TaskController`) - Camada de apresentação, responsável pelos endpoints REST
- **Service** (`TaskService`) - Camada de negócio, contém a lógica da aplicação
- **Repository** (`TaskRepository`) - Camada de acesso aos dados
- **Entity** (`TaskEntity`) - Camada de modelo, representa as entidades do banco

## 📊 Status Codes

| Código | Descrição                                  |
| ------ | ------------------------------------------ |
| `200`  | Operação realizada com sucesso             |
| `201`  | Recurso criado com sucesso                 |
| `204`  | Operação realizada sem conteúdo de retorno |
| `404`  | Recurso não encontrado                     |
| `500`  | Erro interno do servidor                   |

## 🔧 Desenvolvimento

### Estrutura das Camadas

1. **Entity** - Define a estrutura dos dados
2. **Repository** - Interface para operações de banco de dados
3. **Service** - Implementa a lógica de negócio
4. **Controller** - Expõe os endpoints REST

### Padrões Implementados

- ✅ **REST API** - Endpoints seguindo padrões RESTful
- ✅ **Dependency Injection** - Injeção de dependências com Spring
- ✅ **Repository Pattern** - Abstração da camada de dados
- ✅ **Service Layer** - Separação da lógica de negócio
- ✅ **Exception Handling** - Tratamento de erros

## 📄 Licença

Este projeto é desenvolvido para fins educacionais.

## 👨‍💻 Autor

**Felipe Mourão**

---

⭐ **Projeto desenvolvido com Spring Boot e Spring Data JPA**
