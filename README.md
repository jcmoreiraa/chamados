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
Content-Length: 0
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

[]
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

[]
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

[]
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

[]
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

[]
```

**Explicação:** O chamado 11 já foi excluído, então uma nova tentativa de exclusão retorna 404.

---

## Análise técnica

## Alterações em relação ao Trabalho 01

- **Armazenamento:** a lista `ArrayList` que ficava dentro do controller foi removida. Os chamados agora são gravados em uma tabela do PostgreSQL.
- **Modelo:** `Chamado` deixou de ser um `record` e passou a ser uma classe anotada com `@Entity`, com getters e setters. O `id` não é mais controlado por um contador no controller: é gerado pelo banco (`@GeneratedValue(strategy = GenerationType.IDENTITY)`).
- **Repository:** foi criado o `ChamadoRepository`, que o controller recebe por injeção no construtor e usa em todas as operações.
- **Dados iniciais:** os 10 chamados fictícios, antes declarados na própria lista, passaram para a classe `DadosIniciais`, que os insere no banco apenas se a tabela estiver vazia.
- **DTOs:** o `POST` e o `PUT` recebem `ChamadoEntradaDTO`, e todas as respostas com chamados usam `ChamadoSaidaDTO`. O JSON dos endpoints do Trabalho 01 foi preservado.
- **Novos endpoints:** `PUT /chamados/{id}` e `DELETE /chamados/{id}`.
- **Erros 404:** a busca de um chamado inexistente passou a ser feita pelo método `obter(id)`, que lança um `ResponseStatusException` com 404 e é usado na consulta por ID, na atualização e na exclusão.
- **Filtros, busca e resumo:** os laços `for` sobre a lista foram substituídos por métodos do repository (`findBySetorIgnoreCase`, `findByPrioridade`, `findByTituloContainingIgnoreCase`, `findByPrioridadeAndStatusNot` e `countByStatus`).
- **Configuração:** o `pom.xml` ganhou as dependências `spring-boot-starter-data-jpa` e o driver `postgresql`, e o `application.properties` passou a conter os dados de conexão com o banco.

## Como o Spring Data JPA e o Repository substituíram a lista em memória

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

## Como funciona a persistência no PostgreSQL

A entidade `Chamado` é mapeada para a tabela `chamado`, onde cada atributo vira uma coluna. As colunas `prioridade` e `status` são gravadas como texto (`@Enumerated(EnumType.STRING)`), por exemplo `ALTA` e `EM_ANDAMENTO`.

A conexão é configurada no `application.properties` (URL, usuário e senha do banco). O Spring Data JPA, usando o Hibernate como implementação do JPA, converte cada chamada do repository em comandos SQL (`INSERT`, `SELECT`, `UPDATE`, `DELETE`) e os envia ao PostgreSQL por meio do driver JDBC. Com `spring.jpa.show-sql=true`, esses comandos aparecem no console. Com `spring.jpa.hibernate.ddl-auto=update`, o Hibernate cria a tabela se ela não existir.

Os dados ficam armazenados pelo próprio PostgreSQL, em disco, e não na memória da aplicação. Por isso, ao reiniciar a aplicação, a tabela e os chamados continuam no banco e são lidos novamente. Os 10 chamados iniciais não são duplicados, porque `DadosIniciais` só os insere quando `count()` indica que a tabela está vazia.