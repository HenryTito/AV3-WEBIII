# AutoManager API - AV3

API REST desenvolvida com Spring Boot para gerenciamento de uma oficina automotiva, incluindo empresas, usuários, veículos, vendas, mercadorias, serviços e muito mais.

Esta versão **AV3** implementa os **quatro níveis de maturidade REST (Richardson Maturity Model - RMM)**, com **HATEOAS** para navegação entre recursos, arquitetura em camadas (Controller → Service → Repository) e sub-recursos aninhados.

---

## 📌 Proposta da Atividade

Construção de uma API REST madura para gerenciamento de uma empresa de serviços automotivos, aplicando os **4 níveis do Richardson Maturity Model**:

### ✅ Nível 0 — HTTP como transporte
Uso de requisições HTTP e JSON para comunicação cliente-servidor.

### ✅ Nível 1 — Recursos definidos por URI
Separação clara das entidades em endpoints próprios com sub-recursos aninhados:
- `/empresa`, `/usuario`, `/veiculo`, `/venda`
- `/empresa/{id}/usuario`, `/usuario/{id}/email`, `/usuario/{id}/venda`, etc.

### ✅ Nível 2 — Verbos HTTP corretos
Uso adequado de métodos `GET`, `POST`, `PUT`, `DELETE` com códigos de resposta apropriados:
- `200 OK`, `201 Created`, `204 No Content`, `400 Bad Request`, `404 Not Found`

### ✅ Nível 3 — HATEOAS
As respostas retornam links navegáveis no campo `_links`:

```json
"_links": {
  "self": {
    "href": "http://localhost:8080/usuario/1"
  },
  "usuarios": {
    "href": "http://localhost:8080/usuarios"
  }
}
```

---

## 🗂️ Estrutura do Projeto

```
src/main/java/com/autobots/automanager/
├── controles/        → Controllers (rotas da API)
├── servicos/         → Regras de negócio
├── repositorios/     → Acesso ao banco de dados
├── entitades/        → Modelos JPA
├── dto/              → Objetos de transferência de dados
├── adicionadorLink/  → HATEOAS Model Assemblers
└── enumeracoes/      → Enums (PerfilUsuario, TipoDocumento, TipoVeiculo)
```

---

## ▶️ Como Rodar o Projeto

### 1. Clonar o repositório

```bash
git clone <url-do-repositorio>
```

### 2. Configurar o banco de dados

Vá até:

```
src/main/resources/application.properties
```

Altere conforme seu banco (o banco é criado automaticamente se não existir):

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/av3DW3?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=sua_senha
```

### 3. Rodar a aplicação

**▶️ Pela IDE (recomendado — VS Code ou IntelliJ)**
- Execute a classe `AutomanagerApplication`

**▶️ Pelo terminal (Maven instalado)**
```bash
mvn spring-boot:run
```

**▶️ Pelo terminal (sem Maven instalado — Linux/Mac)**
```bash
chmod +x mvnw
./mvnw spring-boot:run
```

> ⚠️ A aplicação popula o banco automaticamente com dados de exemplo ao iniciar (`ddl-auto=create-drop`).

---

## 🌐 Endpoints

### 🏢 Empresa

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | /empresas | Listar todas |
| GET | /empresa/{id} | Buscar por ID |
| POST | /empresa | Cadastrar |
| PUT | /empresa | Atualizar |
| DELETE | /empresa/{id} | Deletar |
| POST | /empresa/{id}/usuario | Adicionar usuário à empresa |
| POST | /empresa/{id}/telefone | Adicionar telefone à empresa |
| POST | /empresa/{id}/endereco | Definir endereço da empresa |
| POST | /empresa/{id}/mercadoria | Adicionar mercadoria à empresa |
| POST | /empresa/{id}/servico | Adicionar serviço à empresa |

**POST /empresa**
```json
{
  "razaoSocial": "Oficina São Paulo Ltda",
  "nomeFantasia": "Oficina SP",
  "endereco": {
    "estado": "São Paulo",
    "cidade": "São Paulo",
    "bairro": "Centro",
    "rua": "Av. Paulista",
    "numero": "1000",
    "codigoPostal": "01310-100",
    "informacoesAdicionais": "Próximo ao metrô"
  },
  "telefones": [
    { "ddd": "11", "numero": "999999999" }
  ]
}
```

**PUT /empresa**
```json
{
  "id": 1,
  "razaoSocial": "Oficina São Paulo Ltda - Atualizada",
  "nomeFantasia": "Oficina SP Nova"
}
```

---

### 👤 Usuário

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | /usuarios | Listar todos |
| GET | /usuario/{id} | Buscar por ID |
| PUT | /usuario | Atualizar |
| DELETE | /usuario/{id} | Deletar |
| POST | /empresa/{id}/usuario | Cadastrar usuário em uma empresa |
| POST | /usuario/{id}/email | Adicionar email |
| POST | /usuario/{id}/telefone | Adicionar telefone |
| POST | /usuario/{id}/documento | Adicionar documento |
| POST | /usuario/{id}/endereco | Definir endereço |
| POST | /usuario/{id}/credencial | Adicionar credencial |
| POST | /usuario/{id}/veiculo | Adicionar veículo |
| POST | /usuario/{id}/venda | Registrar venda (usuário como cliente) |

> Perfis disponíveis: `CLIENTE`, `FUNCIONARIO`, `FORNECEDOR`

**POST /empresa/1/usuario**
```json
{
  "nome": "Maria Silva",
  "nomeSocial": "Mari",
  "perfis": ["CLIENTE"]
}
```

**PUT /usuario**
```json
{
  "id": 1,
  "nome": "Maria Silva Atualizada",
  "nomeSocial": "Mari"
}
```

---

### 🚗 Veículo

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | /veiculos | Listar todos |
| GET | /veiculo/{id} | Buscar por ID |
| PUT | /veiculo | Atualizar |
| DELETE | /veiculo/{id} | Deletar |
| POST | /usuario/{id}/veiculo | Cadastrar veículo para um usuário |

> Tipos disponíveis: `HATCH`, `SEDA`, `SUV`, `PICKUP`, `SW`

**POST /usuario/3/veiculo**
```json
{
  "tipo": "SUV",
  "modelo": "Corolla Cross",
  "placa": "ABC-1234"
}
```

**PUT /veiculo**
```json
{
  "id": 1,
  "modelo": "Corolla Cross GR-S",
  "placa": "XYZ-9999"
}
```

---

### 🛒 Venda

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | /vendas | Listar todas |
| GET | /venda/{id} | Buscar por ID |
| PUT | /venda | Atualizar |
| DELETE | /venda/{id} | Deletar |
| POST | /usuario/{id}/venda | Registrar venda para um cliente |

**POST /usuario/3/venda**
```json
{
  "identificacao": "VENDA-2026-001",
  "funcionarioId": 2,
  "veiculoId": 1,
  "mercadoriaIds": [1],
  "servicoIds": [1, 2]
}
```

**PUT /venda**
```json
{
  "id": 1,
  "identificacao": "VENDA-2026-001-ATUALIZADA",
  "funcionarioId": 2
}
```

---

### 📦 Mercadoria

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | /mercadorias | Listar todas |
| GET | /mercadoria/{id} | Buscar por ID |
| PUT | /mercadoria | Atualizar |
| DELETE | /mercadoria/{id} | Deletar |
| POST | /empresa/{id}/mercadoria | Cadastrar mercadoria para uma empresa |

**POST /empresa/1/mercadoria**
```json
{
  "nome": "Pneu Michelin 175/65 R15",
  "descricao": "Pneu aro 15 para carros de passeio",
  "quantidade": 20,
  "valor": 350.00,
  "fabricao": "2025-01-01T00:00:00.000Z",
  "validade": "2030-01-01T00:00:00.000Z"
}
```

**PUT /mercadoria**
```json
{
  "id": 1,
  "nome": "Pneu Michelin 175/65 R15 - Novo",
  "quantidade": 15,
  "valor": 380.00
}
```

---

### 🔧 Serviço

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | /servicos | Listar todos |
| GET | /servico/{id} | Buscar por ID |
| PUT | /servico | Atualizar |
| DELETE | /servico/{id} | Deletar |
| POST | /empresa/{id}/servico | Cadastrar serviço para uma empresa |

**POST /empresa/1/servico**
```json
{
  "nome": "Troca de óleo",
  "descricao": "Troca de óleo do motor com filtro incluso",
  "valor": 120.00
}
```

**PUT /servico**
```json
{
  "id": 1,
  "nome": "Troca de óleo completa",
  "valor": 150.00
}
```

---

### 📧 Email

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | /emails | Listar todos |
| GET | /email/{id} | Buscar por ID |
| PUT | /email | Atualizar |
| DELETE | /email/{id} | Deletar |
| POST | /usuario/{id}/email | Adicionar email a um usuário |

**POST /usuario/1/email**
```json
{
  "endereco": "usuario@email.com"
}
```

**PUT /email**
```json
{
  "id": 1,
  "endereco": "novo@email.com"
}
```

---

### 📞 Telefone

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | /telefones | Listar todos |
| GET | /telefone/{id} | Buscar por ID |
| PUT | /telefone | Atualizar |
| DELETE | /telefone/{id} | Deletar |
| POST | /usuario/{id}/telefone | Adicionar telefone a um usuário |
| POST | /empresa/{id}/telefone | Adicionar telefone a uma empresa |

**POST /usuario/1/telefone**
```json
{
  "ddd": "11",
  "numero": "987654321"
}
```

**PUT /telefone**
```json
{
  "id": 1,
  "ddd": "11",
  "numero": "912345678"
}
```

---

### 📄 Documento

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | /documentos | Listar todos |
| GET | /documento/{id} | Buscar por ID |
| PUT | /documento | Atualizar |
| DELETE | /documento/{id} | Deletar |
| POST | /usuario/{id}/documento | Adicionar documento a um usuário |

> Tipos disponíveis: `CPF`, `CNPJ`, `RG`, `CNH`, `PASSAPORTE`

**POST /usuario/1/documento**
```json
{
  "tipo": "CPF",
  "numero": "12345678900",
  "dataEmissao": "2020-01-01T00:00:00.000Z"
}
```

**PUT /documento**
```json
{
  "id": 1,
  "numero": "98765432100"
}
```

---

### 📍 Endereço

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | /enderecos | Listar todos |
| GET | /endereco/{id} | Buscar por ID |
| PUT | /endereco | Atualizar |
| DELETE | /endereco/{id} | Deletar |
| POST | /usuario/{id}/endereco | Definir endereço de um usuário |
| POST | /empresa/{id}/endereco | Definir endereço de uma empresa |

**POST /usuario/1/endereco**
```json
{
  "estado": "São Paulo",
  "cidade": "São José dos Campos",
  "bairro": "Centro",
  "rua": "Rua das Flores",
  "numero": "42",
  "codigoPostal": "12245-070",
  "informacoesAdicionais": "Apto 12"
}
```

**PUT /endereco**
```json
{
  "id": 1,
  "rua": "Av. Brasil",
  "numero": "100"
}
```

---

### 🔑 Credencial

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | /credenciais | Listar todas |
| GET | /credencial/{id} | Buscar por ID |
| PUT | /credencial | Atualizar |
| DELETE | /credencial/{id} | Deletar |
| POST | /usuario/{id}/credencial | Adicionar credencial a um usuário |

**POST /usuario/1/credencial**
```json
{
  "nomeUsuario": "maria.silva",
  "senha": "senha123",
  "inativo": false
}
```

**PUT /credencial**
```json
{
  "id": 1,
  "nomeUsuario": "maria.silva.novo",
  "senha": "novaSenha456",
  "inativo": false
}
```

---

## ⚙️ Tecnologias Utilizadas

- Java 21
- Spring Boot 2.6.7
- Spring Data JPA / Hibernate
- Spring HATEOAS
- Lombok
- Maven
- MySQL

---

## 📌 Observações

- O banco é **recriado a cada restart** (`ddl-auto=create-drop`) — dados de teste são inseridos automaticamente
- Todos os recursos retornam `_links` com HATEOAS
- Sub-recursos aninhados dentro das respostas também possuem `_links.self`
- O campo `identificacao` da Venda deve ser único

---

## 👨‍💻 Autor

Desenvolvido por **Henry Tito**
