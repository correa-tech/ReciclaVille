# Reciclaville API

A **API Reciclaville** tem como objetivo **gerenciar o processo de coleta e declaração de materiais recicláveis** entre empresas e a plataforma. Ela permite o cadastro de clientes (empresas), materiais recicláveis e declarações de envio de materiais, além de realizar **cálculos automáticos de compensação** com base em regras de negócio.

Entre as funcionalidades principais estão:

- CRUD de clientes, materiais e usuários;
- Criação e consulta de declarações com itens;
- Cálculos automáticos com base nos materiais e quantidades declaradas.


Este é um projeto de backend desenvolvido em Java utilizando o framework Spring Boot. Ele fornece uma API RESTful para gerenciamento de **clientes**, **materiais** e **declarações**.

## 🧱 Estrutura do Projeto

- **Controller**: Camada responsável por expor os endpoints da API.
- **DTO (Data Transfer Object)**: Objetos usados para transportar dados entre as camadas da aplicação.
- **Exception**: Tratamento centralizado de exceções e erros personalizados.
- **Mapper**: Converte entre modelos da entidade e DTOs.
- **Model**: Entidades principais que representam as tabelas do banco de dados.
- **Repository**: Interfaces que interagem com o banco de dados via Spring Data JPA.

## 🚀 Tecnologias Utilizadas

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Postgres
- Maven ou Gradle

## 🛠️ Como rodar o projeto

1. Clone este repositório:
   ```bash
   git clone https://github.com/seu-usuario/Lab.git
   ```
2. Importe o projeto em sua IDE favorita (como IntelliJ ou Eclipse).
3. Execute a classe `LabApplication.java`.
4. Acesse a API em `http://localhost:8080`.

## 📦 Endpoints Principais

(Exemplos com base na estrutura do projeto. Atualize com os reais conforme implementado)

### Clientes

- `GET /client`: Lista todos os clientes
- `POST /client`: Cria um novo cliente
- `GET /client/{id}`: Lista o Cliente pelo ID
- `PATCH /client/{id}`: Atualiza as informações do cliente
- `DELETE /client/{id}`: Deleta o cliente pelo ID

### Materiais

- `GET /material`: Lista todos os materiais
- `POST /material`: Cadastra um novo material
- `GET /material/{id}`: Lista o material pelo ID
- `PATCH /material/{id}`: Atualiza as informações do material
- `DELETE /material/{id}`: Deleta o material pelo ID

### Declarações

- `GET /declaracao`: Lista todas as declarações
- `POST /declaracao`: Cria uma nova declaração
- `GET /declaracao/{id}`: Lista a declaração pelo ID
- `DELETE /declaracao/{id}`: Deleta o declaração pelo ID

## ⚠️ Tratamento de Erros

A API possui tratamento global de exceções e retorna mensagens padronizadas em caso de erro, como:
- `ResourceNotFoundException`
- `ApiError`

## 📦 Exemplos de Requisições e Respostas (JSON)

### 🧾 ClientDTO

**POST /client** – Enviar:
```json
{
  "name": "Empresa Exemplo LTDA",
  "cnpj": "12345678000199",
  "economicActivity": "Reciclagem de Plásticos",
  "responsible": "João da Silva"
}
```

**GET /client/{id}** – Resposta:
```json
{
  "id": 1,
  "name": "Empresa Exemplo LTDA",
  "cnpj": "12345678000199",
  "economicActivity": "Reciclagem de Plásticos",
  "responsible": "João da Silva"
}
```

---

### 📄 CreateDTODeclaration

**POST /declaracao** – Enviar:
```json
{
  "clientId": 1,
  "startDate": "2025-05-01",
  "endDate": "2025-05-10",
  "items": [
    {
      "materialId": 101,
      "quantity": 250.5
    },
    {
      "materialId": 102,
      "quantity": 120.0
    }
  ]
}
```

---

### 🧾 ItemDeclarationCreateDTO (parte da declaração)

**Parte de CreateDTODeclaration** – item de `items`:
```json
{
  "materialId": 101,
  "quantity": 250.5
}
```

---

### 🧱 MaterialDTO

**POST /material** – Enviar:
```json
{
  "name": "Plástico PET",
  "compensationPercentage": 5.25
}
```

**GET /material/{id}** – Resposta:
```json
{
  "id": 101,
  "name": "Plástico PET",
  "compensationPercentage": 5.25
}
```

## ✍️ Autor

Guilherme Corrêa 
[(https://github.com/correa-tech)]
