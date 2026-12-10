# API de Chamados

## Testes

### 1. Consulta de chamado por ID

**Requisição**

```bash
curl -i http://localhost:8080/chamados/4
```

**Resposta**

```http
HTTP/1.1 200
Content-Type: application/json
Content-Length: 131
Date: Thu, 10 Dec 2026 21:50:19 GMT

{"id":4,"titulo":"Computador fora da tomada","solicitante":"Diego Reis","setor":"Financeiro","prioridade":"ALTA","status":"ABERTO"}
```

**Explicação:** A aplicação já inicia com um chamado com id igual a 4 criado, então a API retorna um 200 com o JSON equivalente.

---

### 2. Consulta de ID inexistente

**Requisição**

```bash
curl -i http://localhost:8080/chamados/67
```

**Resposta**

```http
HTTP/1.1 404
Content-Type: application/json
Transfer-Encoding: chunked
Date: Thu, 10 Dec 2026 21:50:50 GMT

{"timestamp":"2026-12-10T21:58:16.225Z","status":404,"error":"Not Found","message":"Chamado não encontrado","path":"/chamados/67"}
```

**Explicação:** Nenhum chamado possui esse ID, por isso o retorno 404 da requisição.

---

### 3. Cadastro de chamado

**Requisição**

```bash
curl -i -X POST http://localhost:8080/chamados \
  -H "Content-Type: application/json" \
  -d '{"titulo":"Mouse quebrado","solicitante":"Maria","setor":"TI","prioridade":"BAIXA","status":"ABERTO"}'
```

**Resposta**

```http
HTTP/1.1 201
Content-Type: application/json
Content-Length: 109
Date: Thu, 10 Dec 2026 21:58:58 GMT

{"id":11,"titulo":"Mouse quebrado","solicitante":"Maria","setor":"TI","prioridade":"BAIXA","status":"ABERTO"}
```

**Explicação:** A API cria o novo chamado, guarda-o e retorna 201.

---

### 4. Verificação do chamado cadastrado

**Requisição**

```bash
curl -i http://localhost:8080/chamados/11
```

**Resposta**

```http
HTTP/1.1 200
Content-Type: application/json
Content-Length: 109
Date: Thu, 10 Dec 2026 21:59:44 GMT

{"id":11,"titulo":"Mouse quebrado","solicitante":"Maria","setor":"TI","prioridade":"BAIXA","status":"ABERTO"}
```

**Explicação:** o chamado criado no teste anterior é encontrado pelo ID gerado, o que mostra que ele foi salvo.

---

### 5. Resumo por status

**Requisição**

```bash
curl -i http://localhost:8080/chamados/resumo
```

**Resposta**

```http
HTTP/1.1 200
Content-Type: application/json
Content-Length: 55
Date: Thu, 10 Dec 2026 22:00:07 GMT

{"abertos": 6,"emAndamento": 2,"resolvidos": 3,"total": 11}
```

**Explicação:** a API conta os chamados de cada status e retorna a quantidade respectiva de cada categoria, além do total.

---

### 6. Listagem de todos os chamados

**Requisição**

```bash
curl -i http://localhost:8080/chamados
```

**Resposta**

```http
HTTP/1.1 200
Content-Type: application/json
Content-Length: 1366
Date: Thu, 10 Dec 2026 22:00:37 GMT

[{"id":1,"titulo":"Impressora não imprime","solicitante":"Ana Souza","setor":"Financeiro","prioridade":"ALTA","status":"ABERTO"},{"id":2,"titulo":"Sem acesso à rede","solicitante":"Bruno Lima","setor":"RH","prioridade":"ALTA","status":"EM_ANDAMENTO"},{"id":3,"titulo":"Troca de senha","solicitante":"Carla Dias","setor":"Comercial","prioridade":"BAIXA","status":"RESOLVIDO"},{"id":4,"titulo":"Computador fora da tomada","solicitante":"Diego Reis","setor":"Financeiro","prioridade":"ALTA","status":"ABERTO"},{"id":5,"titulo":"Conta bloqueada","solicitante":"Elisa Prado","setor":"Jurídico","prioridade":"ALTA","status":"RESOLVIDO"},{"id":6,"titulo":"Impressora sem toner","solicitante":"Fábio Melo","setor":"RH","prioridade":"BAIXA","status":"ABERTO"},{"id":7,"titulo":"Wi-Fi instável","solicitante":"Gabi Nunes","setor":"Marketing","prioridade":"MEDIA","status":"EM_ANDAMENTO"},{"id":8,"titulo":"Notebook não liga","solicitante":"Hugo Alves","setor":"Comercial","prioridade":"ALTA","status":"ABERTO"},{"id":9,"titulo":"Criar conta de acesso","solicitante":"Iara Costa","setor":"Marketing","prioridade":"MEDIA","status":"RESOLVIDO"},{"id":10,"titulo":"VPN não conecta","solicitante":"João Pires","setor":"TI","prioridade":"MEDIA","status":"ABERTO"},{"id":11,"titulo":"Mouse quebrado","solicitante":"Maria","setor":"TI","prioridade":"BAIXA","status":"ABERTO"}]
```

**Explicação:** Retorna os 10 chamados iniciais mais o chamado 11 cadastrado no teste 3.

---

### 7. Filtro por setor (sem diferenciar maiúsculas)

**Requisição**

```bash
curl -i "http://localhost:8080/chamados/setor?nome=financeiro"
```

**Resposta**

```http
HTTP/1.1 200
Content-Type: application/json
Content-Length: 262
Date: Thu, 10 Dec 2026 22:01:04 GMT

[{"id":1,"titulo":"Impressora não imprime","solicitante":"Ana Souza","setor":"Financeiro","prioridade":"ALTA","status":"ABERTO"},{"id":4,"titulo":"Computador fora da tomada","solicitante":"Diego Reis","setor":"Financeiro","prioridade":"ALTA","status":"ABERTO"}]
```

**Explicação:** Mesmo digitando `financeiro` em minúsculas, a API encontra os chamados do setor `Financeiro` (ids 1 e 4).

---

### 8. Filtro por prioridade

**Requisição**

```bash
curl -i "http://localhost:8080/chamados/prioridade?nivel=alta"
```

**Resposta**

```http
HTTP/1.1 200
Content-Type: application/json
Content-Length: 634
Date: Thu, 10 Dec 2026 22:01:37 GMT

[{"id":1,"titulo":"Impressora não imprime","solicitante":"Ana Souza","setor":"Financeiro","prioridade":"ALTA","status":"ABERTO"},{"id":2,"titulo":"Sem acesso à rede","solicitante":"Bruno Lima","setor":"RH","prioridade":"ALTA","status":"EM_ANDAMENTO"},{"id":4,"titulo":"Computador fora da tomada","solicitante":"Diego Reis","setor":"Financeiro","prioridade":"ALTA","status":"ABERTO"},{"id":5,"titulo":"Conta bloqueada","solicitante":"Elisa Prado","setor":"Jurídico","prioridade":"ALTA","status":"RESOLVIDO"},{"id":8,"titulo":"Notebook não liga","solicitante":"Hugo Alves","setor":"Comercial","prioridade":"ALTA","status":"ABERTO"}]
```

**Explicação:** O valor `alta` é convertido para o enum `ALTA`. Retorna os 5 chamados de prioridade alta (ids 1, 2, 4, 5 e 8), independentemente do status.

---

### 9. Busca pelo título

**Requisição**

```bash
curl -i "http://localhost:8080/chamados/busca?texto=IMPRESSORA"
```

**Resposta**

```http
HTTP/1.1 200
Content-Type: application/json
Content-Length: 251
Date: Thu, 10 Dec 2026 22:02:06 GMT

[{"id":1,"titulo":"Impressora não imprime","solicitante":"Ana Souza","setor":"Financeiro","prioridade":"ALTA","status":"ABERTO"},{"id":6,"titulo":"Impressora sem toner","solicitante":"Fábio Melo","setor":"RH","prioridade":"BAIXA","status":"ABERTO"}]
```

**Explicação:** A busca ignora maiúsculas e minúsculas: `IMPRESSORA` encontra os títulos que contêm "Impressora" (ids 1 e 6).

---

### 10. Chamados críticos

**Requisição**

```bash
curl -i http://localhost:8080/chamados/criticos
```

**Resposta**

```http
HTTP/1.1 200
Content-Type: application/json
Content-Length: 509
Date: Thu, 10 Dec 2026 22:03:16 GMT

[{"id":1,"titulo":"Impressora não imprime","solicitante":"Ana Souza","setor":"Financeiro","prioridade":"ALTA","status":"ABERTO"},{"id":2,"titulo":"Sem acesso à rede","solicitante":"Bruno Lima","setor":"RH","prioridade":"ALTA","status":"EM_ANDAMENTO"},{"id":4,"titulo":"Computador fora da tomada","solicitante":"Diego Reis","setor":"Financeiro","prioridade":"ALTA","status":"ABERTO"},{"id":8,"titulo":"Notebook não liga","solicitante":"Hugo Alves","setor":"Comercial","prioridade":"ALTA","status":"ABERTO"}]
```

**Explicação:** Combina prioridade `ALTA` e status diferente de `RESOLVIDO`. O chamado 5 tem prioridade alta, mas já foi resolvido, por isso não aparece.

---

### 11. Filtro por setor sem correspondência

**Requisição**

```bash
curl -i "http://localhost:8080/chamados/setor?nome=logistica"
```

**Resposta**

```http
HTTP/1.1 200
Content-Type: application/json
Content-Length: 2
```

**Explicação:** Nenhum chamado pertence ao setor Logística, então a API retorna 200 com lista vazia.

---

### 12. Busca por título sem correspondência

**Requisição**

```bash
curl -i "http://localhost:8080/chamados/busca?texto=teclado"
```

**Resposta**

```http
HTTP/1.1 200
Content-Type: application/json
Content-Length: 2
Date: Thu, 10 Dec 2026 22:04:36 GMT
```

**Explicação:** Nenhum título contém "teclado", então a API retorna 200 com lista vazia.

---

### 13. Atualização de chamado

**Requisição**

```bash
curl -i -X PUT http://localhost:8080/chamados/11 \
  -H "Content-Type: application/json" \
  -d '{"titulo":"Mouse sem fio quebrado","solicitante":"Maria","setor":"TI","prioridade":"MEDIA","status":"EM_ANDAMENTO"}'
```

**Resposta**

```http
HTTP/1.1 200
Content-Type: application/json
Content-Length: 123
Date: Thu, 10 Dec 2026 22:05:05 GMT

{"id":11,"titulo":"Mouse sem fio quebrado","solicitante":"Maria","setor":"TI","prioridade":"MEDIA","status":"EM_ANDAMENTO"}
```

**Explicação:** A API busca o chamado 11 (criado no teste 3), altera título, prioridade e status e salva. O `id` continua 11 e a resposta 200 traz os dados atualizados.

---

### 14. Verificação da atualização

**Requisição**

```bash
curl -i http://localhost:8080/chamados/resumo
```

**Resposta**

```http
HTTP/1.1 200
Content-Type: application/json
Content-Length: 55
Date: Thu, 10 Dec 2026 22:05:28 GMT

{"abertos": 5,"emAndamento": 3,"resolvidos": 3,"total": 11}
```

**Explicação:** Comparado ao teste 5, um chamado saiu de `ABERTO` para `EM_ANDAMENTO` e o total continua 11. Isso mostra que o `PUT` modificou o registro existente, sem criar outro.

---

### 15. Atualização de ID inexistente

**Requisição**

```bash
curl -i -X PUT http://localhost:8080/chamados/67 \
  -H "Content-Type: application/json" \
  -d '{"titulo":"Teste","solicitante":"Maria","setor":"TI","prioridade":"BAIXA","status":"ABERTO"}'
```

**Resposta**

```http
HTTP/1.1 404
Content-Type: application/json
Transfer-Encoding: chunked
Date: Thu, 10 Dec 2026 22:05:50 GMT

{"timestamp":"2026-12-10T22:05:50.168Z","status":404,"error":"Not Found","message":"Chamado não encontrado","path":"/chamados/67"}
```

**Explicação:** Não existe chamado com o ID 67, então a API retorna 404 e nada é criado nem alterado.

---

### 16. Exclusão de chamado

**Requisição**

```bash
curl -i -X DELETE http://localhost:8080/chamados/11
```

**Resposta**

```http
HTTP/1.1 204
Date: Thu, 10 Dec 2026 22:07:36 GMT
```

**Explicação:** O chamado 11 é removido do banco. O código 204 indica que a exclusão foi realizada e que não há corpo na resposta.

---

### 17. Verificação da exclusão

**Requisição**

```bash
curl -i http://localhost:8080/chamados/11
```

**Resposta**

```http
HTTP/1.1 404
Content-Type: application/json
Transfer-Encoding: chunked
Date: Thu, 10 Dec 2026 22:07:56 GMT

{"timestamp":"2026-12-10T22:07:56.653Z","status":404,"error":"Not Found","message":"Chamado não encontrado","path":"/chamados/11"}
```

**Explicação:** Após a exclusão, consultar o ID 11 retorna 404, confirmando que o chamado foi removido do banco.

---

### 18. Exclusão de ID inexistente

**Requisição**

```bash
curl -i -X DELETE http://localhost:8080/chamados/11
```

**Resposta**

```http
HTTP/1.1 404
Content-Type: application/json
Transfer-Encoding: chunked
Date: Thu, 10 Dec 2026 22:08:19 GMT

{"timestamp":"2026-12-10T22:08:19.388Z","status":404,"error":"Not Found","message":"Chamado não encontrado","path":"/chamados/11"}
```

**Explicação:** O chamado 11 já foi excluído, então uma nova tentativa de exclusão retorna 404.

---

## Demonstração de persistência

### 1. Cdastro de chamado (antes de reiniciar)

**Requisição**

```bash
curl -i -X POST http://localhost:8080/chamados \
  -H "Content-Type: application/json" \
  -d '{"titulo":"Monitor sem imagem","solicitante":"Paulo","setor":"TI","prioridade":"MEDIA","status":"ABERTO"}'
```

**Resposta**

```http
HTTP/1.1 201
Content-Type: application/json
Content-Length: 113
Date: Thu, 10 Dec 2026 22:08:52 GMT

{"id":12,"titulo":"Monitor sem imagem","solicitante":"Paulo","setor":"TI","prioridade":"MEDIA","status":"ABERTO"}
```

**Explicação:** A API cadastra o chamado e retorna 201. O banco gera o ID 12: o ID 11, do chamado excluído no teste 16, não é reaproveitado.

---

### 2. Encerre a aplicação (`Ctrl+C`) e a inicie novamente (`./mvnw spring-boot:run`) mantendo o PostgreSQL ligado.

---

### 3. Consulta após reiniciar a aplicação

**Requisição**

```bash
curl -i http://localhost:8080/chamados/12
```

**Resposta**

```http
HTTP/1.1 200
Content-Type: application/json
Content-Length: 113
Date: Thu, 10 Dec 2026 22:10:25 GMT

{"id":12,"titulo":"Monitor sem imagem","solicitante":"Paulo","setor":"TI","prioridade":"MEDIA","status":"ABERTO"}
```

**Explicação:** Mesmo depois de a aplicação ter sido reiniciada, o chamado 12 continua disponível. Os dados estão gravados no PostgreSQL, e não na memória da aplicação, como acontecia no Trabalho 01.

---

### 4. Resumo após reiniciar a aplicação

**Requisição**

```bash
curl -i http://localhost:8080/chamados/resumo
```

**Resposta**

```http
HTTP/1.1 200
Content-Type: application/json
Content-Length: 55
Date: Thu, 10 Dec 2026 22:10:41 GMT

{"abertos": 6,"emAndamento": 2,"resolvidos": 3,"total": 11}
```

**Explicação:** O total é 11: os 10 chamados iniciais, menos o chamado 11 excluído, mais o chamado 12 cadastrado. Os chamados iniciais não foram duplicados na reinicialização, porque a classe `DadosIniciais` só os insere quando a tabela está vazia.

---

## Análise técnica

## Quais alterações foram realizadas em relação ao Trabalho 01

- **Armazenamento:** a lista `ArrayList` que ficava dentro do controller foi removida. Os chamados agora são gravados em uma tabela do PostgreSQL.
- **Modelo:** `Chamado` deixou de ser um `record` e passou a ser uma classe anotada com `@Entity`, com getters e setters. O `id` não é mais controlado por um contador no controller: é gerado pelo banco (`@GeneratedValue(strategy = GenerationType.IDENTITY)`).
- **Repository:** foi criado o `ChamadoRepository`, que o controller recebe por injeção no construtor e usa em todas as operações.
- **Dados iniciais:** os 10 chamados fictícios, antes declarados na própria lista, passaram para a classe `DadosIniciais`, que os insere no banco apenas se a tabela estiver vazia.
- **DTOs:** o `POST` e o `PUT` recebem `ChamadoEntradaDTO`, e todas as respostas com chamados usam `ChamadoSaidaDTO`. O JSON dos endpoints do Trabalho 01 foi preservado.
- **Novos endpoints:** `PUT /chamados/{id}` e `DELETE /chamados/{id}`.
- **Erros 404:** a busca de um chamado inexistente passou a ser feita pelo método `obter(id)`, que lança um `ResponseStatusException` com 404 e é usado na consulta por ID, na atualização e na exclusão.
- **Filtros, busca e resumo:** os laços `for` sobre a lista foram substituídos por métodos do repository (`findBySetorIgnoreCase`, `findByPrioridade`, `findByTituloContainingIgnoreCase`, `findByPrioridadeAndStatusNot` e `countByStatus`).
- **Configuração:** o `pom.xml` ganhou as dependências `spring-boot-starter-data-jpa` e o driver `postgresql`, e o `application.properties` passou a conter os dados de conexão com o banco.

## Como o Spring Data JPA e o Repository substituíram o armazenamento em memória

No Trabalho 01, o controller guardava os chamados em uma lista e percorria essa lista para filtrar, buscar e contar. Agora o acesso aos dados é feito pelo `ChamadoRepository`, uma interface que estende `JpaRepository<Chamado, Integer>`.

Essa interface não tem implementação escrita pela equipe: o Spring Data JPA cria a implementação automaticamente quando a aplicação inicia. Ao estender `JpaRepository`, o repository já herda operações prontas, como `findAll`, `findById`, `save`, `delete` e `count`, que fazem o papel de listar, consultar, cadastrar/atualizar, excluir e contar.

Para as consultas específicas, basta declarar métodos cujo nome descreve a busca, e o Spring Data gera a consulta SQL a partir do nome:

| Método do repository | O que faz |
|---|---|
| `findBySetorIgnoreCase(setor)` | chamados do setor, sem diferenciar maiúsculas |
| `findByPrioridade(prioridade)` | chamados da prioridade informada |
| `findByTituloContainingIgnoreCase(titulo)` | títulos que contêm o texto, sem diferenciar maiúsculas |
| `findByPrioridadeAndStatusNot(prioridade, status)` | prioridade informada e status diferente do informado (usado nos críticos) |
| `countByStatus(status)` | quantidade de chamados de um status (usado no resumo) |

O controller não escreve SQL nem percorre coleções: chama o repository e converte as entidades retornadas em `ChamadoSaidaDTO`.

## Como funciona a persistência dos chamados no PostgreSQL

A entidade `Chamado` é mapeada para a tabela `chamado`, onde cada atributo vira uma coluna. As colunas `prioridade` e `status` são gravadas como texto (`@Enumerated(EnumType.STRING)`), por exemplo `ALTA` e `EM_ANDAMENTO`.

A conexão é configurada no `application.properties` (URL, usuário e senha do banco). O Spring Data JPA, usando o Hibernate como implementação do JPA, converte cada chamada do repository em comandos SQL (`INSERT`, `SELECT`, `UPDATE`, `DELETE`) e os envia ao PostgreSQL por meio do driver JDBC. Com `spring.jpa.show-sql=true`, esses comandos aparecem no console. Com `spring.jpa.hibernate.ddl-auto=update`, o Hibernate cria a tabela se ela não existir.

Os dados ficam armazenados pelo próprio PostgreSQL, em disco, e não na memória da aplicação. Por isso, ao reiniciar a aplicação, a tabela e os chamados continuam no banco e são lidos novamente. Os 10 chamados iniciais não são duplicados, porque `DadosIniciais` só os insere quando `count()` indica que a tabela está vazia.

## Qual é a diferença entre entidade JPA e DTO

A **entidade** (`Chamado`) é a classe mapeada para a tabela do banco: tem as anotações JPA (`@Entity`, `@Id`, `@GeneratedValue`, `@Enumerated`) e representa como o dado é armazenado. O **DTO** (Data Transfer Object) é o objeto que trafega pela API, ou seja, define o formato do JSON que entra e sai.

O projeto usa dois DTOs:

- `ChamadoEntradaDTO`: usado no `POST` e no `PUT`. Tem título, solicitante, setor, prioridade e status, mas **não tem o `id`**, então o cliente não consegue escolher nem alterar o identificador, que é sempre gerado pelo banco.
- `ChamadoSaidaDTO`: usado nas respostas. Inclui o `id` e é criado a partir da entidade pelo método `de(...)`.

Separar os dois evita expor a classe de persistência diretamente na API: a estrutura do banco pode mudar sem quebrar o JSON usado pelos clientes, e a API controla exatamente quais campos recebe e devolve. O controller converte entre as duas representações: DTO de entrada para entidade antes de salvar, e entidade para DTO de saída antes de responder.

## Como funcionam as operações de atualização e exclusão

**Atualização (`PUT /chamados/{id}`):** o controller busca o chamado pelo ID com o método `obter(id)`. Se ele não existir, a API responde **404**. Se existir, os campos da entidade são alterados com os setters, usando os valores do `ChamadoEntradaDTO`, e `save(...)` é chamado. Como a entidade já possui um `id`, o JPA executa um `UPDATE` no registro existente, sem criar outro. A API responde **200** com o chamado atualizado.

**Exclusão (`DELETE /chamados/{id}`):** o controller também busca o chamado pelo ID (404 se não existir) e chama `delete(...)` do repository, que executa um `DELETE` no banco. A resposta é **204**, sem corpo. Depois disso, consultar o mesmo ID retorna 404.

## Como configurar e executar a aplicação e o banco de dados

**Pré-requisitos:** Java 21 ou superior e um PostgreSQL acessível na porta 5433 (a configurada no projeto). O jeito mais simples é usar Docker.

**1. Subir o banco de dados**

Com Docker, um único comando cria o PostgreSQL, o usuário, a senha e o banco:

```bash
docker run --name pg-chamados -e POSTGRES_USER=chamados -e POSTGRES_PASSWORD=chamados -e POSTGRES_DB=chamados -p 5433:5432 -d postgres:16
```

Para recriar o banco do zero (apaga todos os dados):

```bash
docker rm -f pg-chamados
```

e rode o `docker run` de novo.

Sem Docker, com um PostgreSQL já instalado, crie o usuário e o banco no `psql`, como administrador:

```sql
CREATE USER chamados WITH PASSWORD 'chamados';
CREATE DATABASE chamados OWNER chamados;
```

**2. Conferir a conexão**

Os dados de conexão ficam em `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5433/chamados
spring.datasource.username=chamados
spring.datasource.password=chamados
spring.jpa.hibernate.ddl-auto=update
```

Se o seu PostgreSQL usa outra porta (por exemplo, a padrão 5432), altere o número da porta na URL.

**3. Executar a aplicação**

```bash
./mvnw spring-boot:run        # Linux/Mac
mvnw.cmd spring-boot:run      # Windows
```

Na primeira execução, o Hibernate cria a tabela `chamado` automaticamente (`ddl-auto=update`) e a classe `DadosIniciais` insere os 10 chamados fictícios, mas somente se a tabela estiver vazia. Nas execuções seguintes os dados existentes são mantidos. A API fica disponível em `http://localhost:8080`.
