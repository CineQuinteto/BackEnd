# Cinequinteto

API de cadastro e listagem de filmes e sessões, seguindo o padrão do `steam-api`. O projeto usa Java 25, Spring Boot 4.2.0, Maven e MySQL.

## Executar no IntelliJ

1. Abra a pasta pelo `pom.xml` como projeto Maven e selecione o JDK 25.
2. No MySQL, crie o banco com `CREATE DATABASE IF NOT EXISTS cinequinteto;`.
3. Na configuração de execução de `CinequintetoApplication`, informe `CINEQUINTETO_DB_USUARIO` e `CINEQUINTETO_DB_SENHA` nas variáveis de ambiente. A URL padrão é `jdbc:mysql://localhost:3306/cinequinteto`.
4. Execute `CinequintetoApplication`. O Spring cria as tabelas `tb_filme` e `tb_sessao`. Dados da versão anterior ficam nas tabelas anteriores.

## Testar no Postman

Use `http://localhost:8080`. Nos POSTs, selecione **Body → raw → JSON**. POST e GET retornam HTTP 200.

**POST /api/filmes**

```json
{"titulo":"Interestelar","genero":"Ficção científica","sinopse":"Uma viagem em busca de um novo lar.","classificacao":"10 anos","duracao":169,"cartaz":"./src/assets/images/filmes/interestelar.jpg"}
```

**GET /api/filmes** lista os filmes cadastrados.

**POST /api/sessoes**

```json
{"filme":"Interestelar","unidade":"Quinteto Shopping Central","sala":"1","formato":"2D","data":"2027-01-15","horario":"14:30","precoInteira":30.00,"precoMeia":15.00}
```

**GET /api/sessoes** lista as sessões cadastradas. A sessão guarda o título do filme em um campo de texto.

## Classes

- `CinequintetoApplication` inicia o Spring Boot.
- `Filme` e `Sessao` representam as tabelas e usam campos privados, getters e setters.
- `FilmeRepository` e `SessaoRepository` usam `JpaRepository`, como o `JogoRepository` do steam-api.
- `FilmeController` e `SessaoController` recebem o repositório com `@Autowired`. O GET chama `findAll()` e o POST chama `save()`. O cadastro deixa o ID para o banco gerar.

A versão simplificada oferece as quatro rotas acima. Cadastro de usuários, login, pedidos, pagamentos, reservas, cardápio, edição e exclusão foram retirados junto com as classes que os implementavam. Os exemplos são para chamadas pelo Postman. Integração por navegador entre origens diferentes exigirá configuração adicional.

