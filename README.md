# async-consumer

Cliente consumidor assíncrono (cliente HTTP) para a API externa que expõe endpoints `/clientes`.

Configuração
- Configure o URL da API alvo em `src/main/resources/application.yml`:

```yaml
async:
  service:
    base-url: http://localhost:8080
```

Build e execução

```bash
mvn -U -DskipTests package
java -jar target/async-consumer-0.0.1-SNAPSHOT.jar
```

Uso do `ClienteClient` (exemplos)

- `findAll()` -> GET `/clientes`
- `findById(id)` -> GET `/clientes/{id}`
- `create(dto)` -> POST `/clientes`
- `update(id, dto)` -> PUT `/clientes/{id}`
- `delete(id)` -> DELETE `/clientes/{id}`

Exemplo rápido (injeção Spring):

```java
@Autowired
private ClienteClient client;

List<ClienteDto> all = client.findAll();
Optional<ClienteDto> maybe = client.findById(1L);
```

Onde implementar a lógica de negócio
- Os artefatos em `src/main/java/luz/erick/async/consumer/service` definem a interface `ClienteService`.
- Implemente a classe que consome `ClienteClient` e coloque a lógica de negócio lá. Atualmente os serviços são apenas stubs/TODO.
