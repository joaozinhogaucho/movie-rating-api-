# Movie Rating API

API REST em Java com Spring Boot para consultar notas de filmes no IMDb utilizando a [OMDb API](https://www.omdbapi.com/).

## Tecnologias

- Java 17
- Spring Boot 3.2.5
- Maven
- OMDb API (proxy para dados do IMDb)

## Arquitetura

O projeto segue princípios de **Clean Code** com separação clara de responsabilidades:

```
src/main/java/com/movieratingapi/
├── config/          # Configurações (RestClient, properties)
├── controller/      # Camada de entrada (endpoints REST)
├── service/         # Regras de negócio
├── client/          # Comunicação com APIs externas (OMDb)
├── dto/             # Objetos de transferência de dados
└── exception/       # Tratamento global de erros
```

## Pré-requisitos

1. Java 17+
2. Maven 3.8+
3. Chave da OMDb API — obtenha gratuitamente em [omdbapi.com/apikey.aspx](https://www.omdbapi.com/apikey.aspx)

## Configuração

Defina a variável de ambiente com sua chave da OMDb API:

```bash
export OMDB_API_KEY=sua_chave_aqui
```

Ou adicione no `application.yml`:

```yaml
omdb:
  api-key: sua_chave_aqui
```

## Executando

```bash
./mvnw spring-boot:run
```

## Endpoint

### POST `/api/movies/rating`

Consulta a nota IMDb de um filme pelo nome.

**Request:**

```json
{
  "title": "The Matrix"
}
```

**Response (200):**

```json
{
  "title": "The Matrix",
  "year": "1999",
  "imdbRating": "8.7",
  "imdbId": "tt0133093",
  "genre": "Action, Sci-Fi",
  "plot": "When a beautiful stranger leads computer hacker Neo to a forbidding underworld..."
}
```

**Erro — Filme não encontrado (404):**

```json
{
  "status": 404,
  "message": "Filme não encontrado: FilmeInexistente",
  "timestamp": "2024-01-01T12:00:00"
}
```

## Testes

```bash
./mvnw test
```

## Licença

MIT
