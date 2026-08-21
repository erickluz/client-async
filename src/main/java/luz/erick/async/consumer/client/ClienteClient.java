package luz.erick.async.consumer.client;

import java.util.List;
import java.util.Optional;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import luz.erick.async.consumer.dto.ClienteDto;

@Service
public class ClienteClient {

    RestClient restClient;

    public ClienteClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public List<ClienteDto> findAll() {
        return restClient
            .get()
            .uri("/clientes")
            .retrieve()
            .body(new ParameterizedTypeReference<List<ClienteDto>>() {});
    }

    public Optional<ClienteDto> findById(Long id) {
        ClienteDto cliente = restClient
            .get()
            .uri("/clientes/{id}", id)
            .retrieve()
            .body(ClienteDto.class);
        return Optional.ofNullable(cliente);
    }

    public ClienteDto create(ClienteDto dto) {
        return restClient
            .post()
            .uri("/clientes")
            .body(dto)
            .retrieve()
            .body(ClienteDto.class);
    }

    public Optional<ClienteDto> update(Long id, ClienteDto dto) {
        ClienteDto cliente = restClient
            .put()
            .uri("/clientes")
            .body(dto)
            .retrieve()
            .body(ClienteDto.class);
        return Optional.ofNullable(cliente);
    }

    public boolean delete(Long id) {
        return restClient
            .delete()
            .uri("/clientes/{id}")
            .retrieve()
            .toBodilessEntity()
            .getStatusCode()
            .is2xxSuccessful();
    }

}
