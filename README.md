# Desafio Itaú: API de Transações

API REST que recebe transações e calcula estatísticas dos últimos 60 segundos.
Os dados ficam em memória, sem banco de dados nem cache, como pede o
[desafio](https://github.com/rafaellins-itau/desafio-itau-vaga-99-junior).

## Tecnologias

- Java 21
- Spring Boot 4
- Bean Validation
- Lombok
- Maven

## Como rodar

Você só precisa do Java 21 instalado.

```bash
git clone https://github.com/DaviMancuso/desafio-itau-transacoes-api.git
cd desafio-itau-transacoes-api
./mvnw spring-boot:run
```

No Windows, use `.\mvnw.cmd spring-boot:run`.

A API sobe em `http://localhost:8080`.

## Endpoints

| Método | Rota | O que faz | Respostas |
|---|---|---|---|
| POST | `/transacao` | Registra uma transação | 201, 400, 422 |
| DELETE | `/transacao` | Apaga todas as transações | 200 |
| GET | `/estatistica` | Estatísticas dos últimos 60 segundos | 200 |

### POST /transacao

```json
{
  "valor": 100.50,
  "dataHora": "2026-12-25T12:00:00-03:00"
}
```

- `201`: transação registrada
- `422`: campo faltando, valor negativo ou data no futuro
- `400`: JSON inválido

### GET /estatistica

```json
{
  "count": 2,
  "sum": 120.50,
  "avg": 60.25,
  "min": 20.00,
  "max": 100.50
}
```

Sem transações no período, todos os campos voltam zerados.

## Configuração

O período das estatísticas fica no `application.properties`:

```properties
estatistica.intervalo-segundos=60
```

## Decisões técnicas

- **`BigDecimal`** nos valores, para não ter erro de arredondamento com dinheiro.
- **`ConcurrentLinkedQueue`** para guardar os dados, porque a API pode receber
  várias requisições ao mesmo tempo.
- **`OffsetDateTime`** nas datas, para comparar horários de fusos diferentes.
- **`@RestControllerAdvice`** para tratar os erros em um lugar só.

## Próximos passos

- Testes automatizados
- Health check
- Documentação com Swagger
- Dockerfile
