# Hearthstone Cards API

API REST para cadastro, consulta e exclusão de cartas do jogo Hearthstone, desenvolvida com **Java 21** e **Spring Boot 3**.

A aplicação foi projetada para rodar de forma 100% autônoma (*standalone*) utilizando um banco de dados em memória, eliminando a necessidade de qualquer configuração ou instalação de infraestrutura externa (como Docker ou bancos tradicionais).

## Tecnologias utilizadas

- Java 21
- Spring Boot 3 (Web, Data JPA, Validation)
- H2 Database (Banco de dados em memória)
- Lombok
- Maven

## Modelo de dados (Carta)

| Campo      | Tipo      | Regras                                              |
|------------|-----------|-----------------------------------------------------|
| id         | Long      | Gerado automaticamente                               |
| nome       | String    | Obrigatorio                                          |
| descricao  | String    | Obrigatorio                                          |
| ataque     | Integer   | Obrigatorio, entre 0 e 10                            |
| defesa     | Integer   | Obrigatorio, entre 0 e 10                            |
| tipo       | Enum      | `MAGIA` ou `CRIATURA`                                |
| classe     | Enum      | `MAGO`, `PALADINO`, `CACADOR`, `DRUIDA`, `QUALQUER`  |

## Pre-requisitos

- Java 21 (JDK)
- Maven 3.9+

## Como rodar a aplicação

1. Clone o repositório para sua máquina local.
2. Na raiz do projeto, compile o projeto com o Maven:

```bash
mvn clean install
```

## Execute a aplicação utilizando o plugin do Spring Boot:

```bash
mvn spring-boot:run
```

## Console do H2 (Interface Gráfica)

A aplicação conta com uma interface web nativa do H2 para visualização e gerenciamento das tabelas em tempo real. Com a API rodando, acesse no seu navegador:

URL: http://localhost:8080/h2-console

```
JDBC URL: jdbc:h2:mem:hearthstone_db

User Name: sa

Password: (deixe em branco)
```

Clique em Connect para visualizar a tabela CARTA e executar queries SQL diretamente pelo painel.

## Endpoints da API

Todos os endpoints estao sob o path base `/carta`.

### Cadastrar carta

```
POST /carta
```

**Body (JSON):**

```json
{
  "nome": "Mago de Fogo",
  "descricao": "Causa 3 de dano a uma criatura inimiga ao entrar em campo",
  "ataque": 4,
  "defesa": 3,
  "tipo": "CRIATURA",
  "classe": "MAGO"
}
```

**Resposta:** `201 Created` com a carta cadastrada (incluindo o `id` gerado).

Caso algum campo seja invalido (ex: `ataque` maior que 10, `nome` em branco), a API retorna `400 Bad Request` com a lista dos campos invalidos.

### Listar / consultar cartas

```
GET /carta
```

Retorna todas as cartas cadastradas. 

### Consulltar com filtros

```
GET /carta/filtrar
```

Aceita os seguintes parametros opcionais, que podem ser combinados:

| Parametro | Tipo    | Exemplo                          |
|-----------|---------|-----------------------------------|
| `id`      | Long    | `/carta/filtrar?id=1`                     |
| `nome`    | String  | `/carta/filtrar?nome=Fogo` (busca parcial)|
| `classe`  | Enum    | `/carta/filtrar?classe=MAGO`              |
| `tipo`    | Enum    | `/carta/filtrar?tipo=CRIATURA`            |

### Buscar carta por ID

```
GET /carta/{id}
```

Retorna a carta correspondente ou `404 Not Found` caso o id nao exista.

### Excluir carta

```
DELETE /carta/{id}
```

**Resposta:** `204 No Content` em caso de sucesso, ou `404 Not Found` caso o id nao exista.

Como o banco H2 opera 100% em memória RAM, todos os dados cadastrados serão resetados automaticamente sempre que a aplicação Java for interrompida ou reiniciada.

## Collection do Postman

A collection com exemplos de todas as requisicoes (cadastro, consultas com filtros e exclusao) esta disponivel em:

```
postman/Hearthstone-Cards-API.postman_collection.json
```

Para usar:

1. Abra o Postman.
2. Clique em **Import** > **File** e selecione o arquivo acima.
3. A collection ja vem com a variavel `baseUrl` configurada para `http://localhost:8080`.

## Estrutura do projeto

```
src/main/java/com/hearthstone/cards
├── controller     -> Endpoints REST (CartaController)
├── service        -> Regras de negocio (CartaService)
├── repository     -> Acesso a dados (CartaRepository)
├── model           -> Entidade JPA e Enums (Carta, TipoCarta, ClasseCarta)
├── dto             -> Objetos de request/response (CartaRequestDTO, CartaResponseDTO)
└── exception       -> Excecoes customizadas e GlobalExceptionHandler
```
