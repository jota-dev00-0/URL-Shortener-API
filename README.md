# 🔗 URL Shortener API

> REST API para encurtamento de URLs construída com Java 21, Spring Boot 4 e PostgreSQL.

## Tecnologias

- **Java 21** com Virtual Threads habilitadas
- **Spring Boot 4.0.x** + Spring Framework 7
- **PostgreSQL 16** via Docker
- **Flyway** para versionamento do schema
- **Lombok** para redução de boilerplate

## Endpoints

| Método | Rota | Descrição |
|--------|------|-----------|
| `POST` | `/api/urls` | Encurta uma URL |
| `GET` | `/r/{code}` | Redireciona para a URL original |
| `GET` | `/api/urls/{code}/stats` | Retorna estatísticas da URL |
| `DELETE` | `/api/urls/{code}` | Desativa o link (soft delete) |
| `GET` | `/api/urls` | Lista todas as URLs ativas (paginado) |

## Como rodar

### Pré-requisitos

- Java 21+
- Docker e Docker Compose

### 1. Clone o repositório

```bash
git clone https://github.com/seu-usuario/url-shortener-api.git
cd url-shortener-api
```

### 2. Suba o banco de dados

```bash
docker compose up -d db
```

### 3. Rode a aplicação

```bash
./mvnw spring-boot:run
```

A API estará disponível em `http://localhost:8080`.

## Exemplos de uso

### Encurtar uma URL

```bash
curl -X POST http://localhost:8080/api/urls \
  -H "Content-Type: application/json" \
  -d '{"fullUrl": "https://www.google.com"}'
```

```json
{
  "shortCode": "a1b2c3d"
}
```

### Acessar o redirect

```bash
curl -L http://localhost:8080/r/a1b2c3d
```

### Ver estatísticas

```bash
curl http://localhost:8080/api/urls/a1b2c3d/stats
```

```json
{
  "originalUrl": "https://www.google.com",
  "shortCode": "a1b2c3d",
  "createdAt": "2026-04-30T15:00:00"
}
```

### Desativar um link

```bash
curl -X DELETE http://localhost:8080/api/urls/a1b2c3d
```

### Listar URLs ativas

```bash
curl http://localhost:8080/api/urls?page=0&size=10
```

## Variáveis de ambiente

| Variável | Descrição | Padrão |
|----------|-----------|--------|
| `POSTGRES_DB` | Nome do banco | `urlshortener` |
| `POSTGRES_USER` | Usuário do banco | `urluser` |
| `POSTGRES_PASSWORD` | Senha do banco | — |

Configure em um arquivo `.env` na raiz do projeto (veja `.env.example`).

## Estrutura do projeto

```
src/main/java/com/
└── controller/       # Camada HTTP
└── service/          # Regras de negócio
└── repository/       # Acesso ao banco
└── entity/           # Entidades JPA
└── dto/              # Objetos de transferência
└── exception/        # Tratamento de erros

src/main/resources/
└── application.properties
└── db/migration/     # Scripts Flyway
```

## Licença

MIT