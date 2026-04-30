# 🧸 CP2 - API REST Brinquedos Infantis

> Projeto desenvolvido para a disciplina de **Java Advanced** — FIAP  
> Checkpoint 2 — API REST com Spring Boot + Oracle Database

---

## 👥 Integrantes

| Nome | RM |
|------|----|
| Gustavo Gomes Martins | RM555999 |
| Pedro dos Anjos | RM563832 |

---

## 📋 Descrição

API REST completa para gerenciamento de **brinquedos infantis** (0 a 14 anos).  
Desenvolvida com **Spring Boot**, **JPA/Hibernate** e **Oracle Database**, seguindo o padrão CRUD e boas práticas de desenvolvimento.

---

## 🛠️ Tecnologias Utilizadas

| Tecnologia | Versão |
|-----------|--------|
| Java | 17 |
| Spring Boot | 3.2.5 |
| Maven | 3.9+ |
| Oracle Database | 19c+ |
| ojdbc11 | Runtime |
| Spring Data JPA | 3.2.5 |
| Bean Validation | Jakarta |
| Spring Web | 3.2.5 |

---

## 📁 Estrutura do Projeto

```
src/
└── main/
    ├── java/fiap/com/br/cp2/
    │   ├── Cp2Application.java          ← Classe principal
    │   ├── controller/
    │   │   └── BrinquedoController.java ← Endpoints REST
    │   ├── service/
    │   │   └── BrinquedoService.java    ← Regras de negócio
    │   ├── repository/
    │   │   └── BrinquedoRepository.java ← Acesso ao banco
    │   ├── entity/
    │   │   └── Brinquedo.java           ← Mapeamento da tabela
    │   ├── dto/
    │   │   └── BrinquedoDTO.java        ← Transferência de dados + validações
    │   └── exception/
    │       ├── BrinquedoNotFoundException.java ← Exceção 404
    │       └── GlobalExceptionHandler.java     ← Handler global de erros
    └── resources/
        ├── application.properties       ← Configurações Oracle
        └── script.sql                   ← Script de criação da tabela
```

---

## ⚙️ Configuração do Banco de Dados Oracle

Edite o arquivo `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:oracle:thin:@oracle.fiap.com.br:1521:ORCL
spring.datasource.username=SEU_RM_AQUI
spring.datasource.password=SUA_SENHA_AQUI
```

> 💡 Substitua `SEU_RM_AQUI` pelo seu RM e `SUA_SENHA_AQUI` pela sua senha FIAP.

---

## 🗄️ Script SQL

Execute o script `src/main/resources/script.sql` no **Oracle SQL Developer** antes de rodar a aplicação:

```sql
CREATE SEQUENCE SEQ_BRINQUEDOS START WITH 1 INCREMENT BY 1;

CREATE TABLE TDS_TB_BRINQUEDOS (
    ID_BRINQUEDO     NUMBER(10)    NOT NULL,
    NM_BRINQUEDO     VARCHAR2(100) NOT NULL,
    TP_BRINQUEDO     VARCHAR2(50)  NOT NULL,
    NR_CLASSIFICACAO NUMBER(2)     NOT NULL,
    DS_TAMANHO       VARCHAR2(20)  NOT NULL,
    VL_PRECO         NUMBER(10,2)  NOT NULL,
    CONSTRAINT PK_BRINQUEDO PRIMARY KEY (ID_BRINQUEDO)
);
```

---

## 🚀 Como Rodar o Projeto

### Pré-requisitos
- Java 17 instalado
- Maven 3.9+
- Oracle SQL Developer configurado e acessível
- IntelliJ IDEA (recomendado)

### Passos

**1. Clone o repositório**
```bash
git clone https://github.com/gugomesx10/CP2-Java
cd cp2
```

**2. Configure o banco de dados**  
Edite `application.properties` com suas credenciais Oracle.

**3. Execute o script SQL**  
Abra o Oracle SQL Developer e execute o arquivo `script.sql`.

**4. Rode a aplicação**
```bash
mvn spring-boot:run
```

Ou pela IDE: clique com o botão direito em `Cp2Application.java` → **Run**.

**5. A API estará disponível em:**
```
http://localhost:8080/brinquedos
```

---

## 📡 Endpoints da API

### Base URL: `http://localhost:8080`

| Método | Endpoint | Descrição | Status |
|--------|----------|-----------|--------|
| GET | `/brinquedos` | Lista todos os brinquedos | 200 OK |
| GET | `/brinquedos/{id}` | Busca brinquedo por ID | 200 OK / 404 |
| POST | `/brinquedos` | Cria novo brinquedo | 201 Created |
| PUT | `/brinquedos/{id}` | Atualiza brinquedo | 200 OK / 404 |
| DELETE | `/brinquedos/{id}` | Exclui brinquedo | 204 No Content / 404 |

---

## 🧪 Exemplos JSON para Postman / Insomnia

### ✅ POST — Criar Brinquedo
**URL:** `POST http://localhost:8080/brinquedos`  
**Headers:** `Content-Type: application/json`

```json
{
  "nome": "Hot Wheels",
  "tipo": "Carrinho",
  "classificacao": 10,
  "tamanho": "Pequeno",
  "preco": 29.90
}
```

**Resposta (201 Created):**
```json
{
  "id": 1,
  "nome": "Hot Wheels",
  "tipo": "Carrinho",
  "classificacao": 10,
  "tamanho": "Pequeno",
  "preco": 29.90
}
```

📸 **Evidência — POST:**

![POST - Criar Brinquedo](img/img.png)

---

### ✅ GET — Listar Todos
**URL:** `GET http://localhost:8080/brinquedos`

**Resposta (200 OK):**
```json
[
  {
    "id": 1,
    "nome": "Hot Wheels",
    "tipo": "Carrinho",
    "classificacao": 10,
    "tamanho": "Pequeno",
    "preco": 29.90
  },
  {
    "id": 2,
    "nome": "LEGO Classic",
    "tipo": "Blocos de Montar",
    "classificacao": 6,
    "tamanho": "Grande",
    "preco": 199.90
  }
]
```

📸 **Evidência — GET (Listar Todos):**

![GET - Listar Todos](img/img_1.png)

---

### ✅ GET — Buscar por ID
**URL:** `GET http://localhost:8080/brinquedos/1`

**Resposta (200 OK):**
```json
{
  "id": 1,
  "nome": "Hot Wheels",
  "tipo": "Carrinho",
  "classificacao": 10,
  "tamanho": "Pequeno",
  "preco": 29.90
}
```

**Resposta (404 Not Found):**
```json
{
  "timestamp": "2026-04-28T10:30:00",
  "status": 404,
  "erro": "Não Encontrado",
  "mensagem": "Brinquedo não encontrado com ID: 99"
}
```

📸 **Evidência — GET (Buscar por ID):**

![GET - Buscar por ID](img/img_7.png)

---

### ✅ PUT — Atualizar Brinquedo
**URL:** `PUT http://localhost:8080/brinquedos/1`  
**Headers:** `Content-Type: application/json`

```json
{
  "nome": "Hot Wheels Edição Especial",
  "tipo": "Carrinho",
  "classificacao": 8,
  "tamanho": "Pequeno",
  "preco": 49.90
}
```

**Resposta (200 OK):**
```json
{
  "id": 1,
  "nome": "Hot Wheels Edição Especial",
  "tipo": "Carrinho",
  "classificacao": 8,
  "tamanho": "Pequeno",
  "preco": 49.90
}
```

📸 **Evidência — PUT (Atualizar):**

![PUT - Atualizar Brinquedo](img/img_2.png)

---

### ✅ DELETE — Excluir Brinquedo
**URL:** `DELETE http://localhost:8080/brinquedos/1`

**Resposta (204 No Content):** *(sem corpo)*

📸 **Evidência — DELETE:**

![DELETE - Excluir Brinquedo](img/img_3.png)

---

### ❌ Erro de Validação (400 Bad Request)

```json
{
  "timestamp": "2026-04-28T10:30:00",
  "status": 400,
  "erro": "Dados Inválidos",
  "mensagem": "Verifique os campos obrigatórios.",
  "campos": {
    "nome": "O nome do brinquedo é obrigatório.",
    "classificacao": "A classificação máxima é 14 anos (infantil)."
  }
}
```

---

## ✅ Validações (Bean Validation)

| Campo | Regra |
|-------|-------|
| `nome` | @NotBlank, @Size(min=2, max=100) |
| `tipo` | @NotBlank, @Size(min=2, max=50) |
| `classificacao` | @NotNull, @Min(0), @Max(14) |
| `tamanho` | @NotBlank, @Size(min=2, max=20) |
| `preco` | @NotNull, @DecimalMin("0.01") |

---

## 🗃️ Evidências — Oracle SQL Developer

Abaixo estão as capturas de tela do banco de dados Oracle, comprovando a criação da tabela `TDS_TB_BRINQUEDOS` e os registros inseridos.

📸 **Tabela no Oracle SQL Developer — Estrutura / Dados:**

![Oracle SQL - Tabela](img/img_5.png)

![Oracle SQL - Registros](img/img_6.png)

---

## 📝 Licença

Projeto acadêmico — FIAP 2026. Todos os direitos reservados.
