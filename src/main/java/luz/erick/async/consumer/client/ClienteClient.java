package luz.erick.async.consumer.client;

import luz.erick.async.consumer.dto.ClienteDto;
import luz.erick.async.consumer.exception.ApiClientException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Component
public class ClienteClient {

    private final WebClient webClient;

    public ClienteClient(WebClient webClient) {
        this.webClient = webClient;
    }

    public List<ClienteDto> findAll() {
        try {
            return Objects.requireNonNull(
                    webClient.get()
                            .uri("/clientes")
                            .retrieve()
                            .bodyToFlux(ClienteDto.class)
                            .collectList()
                            .block()
            );
        } catch (Exception e) {
            throw new ApiClientException("Failed to call findAll", e);
        }
    }

    public Optional<ClienteDto> findById(Long id) {
        try {
            Mono<Optional<ClienteDto>> mono = webClient.get()
                    .uri(uriBuilder -> uriBuilder.path("/clientes/{id}").build(id))
                    .exchangeToMono(response -> mapToOptional(response, ClienteDto.class));

            return mono.block();
        } catch (Exception e) {
            throw new ApiClientException("Failed to call findById", e);
        }
    }

    public ClienteDto create(ClienteDto dto) {
        try {
            return webClient.post()
                    .uri("/clientes")
                    .bodyValue(dto)
                    .retrieve()
                    .bodyToMono(ClienteDto.class)
                    .block();
        } catch (Exception e) {
            throw new ApiClientException("Failed to call create", e);
        }
    }

    public Optional<ClienteDto> update(Long id, ClienteDto dto) {
        try {
            Mono<Optional<ClienteDto>> mono = webClient.put()
                    .uri(uriBuilder -> uriBuilder.path("/clientes/{id}").build(id))
                    .bodyValue(dto)
                    .exchangeToMono(response -> mapToOptional(response, ClienteDto.class));

            return mono.block();
        } catch (Exception e) {
            throw new ApiClientException("Failed to call update", e);
        }
    }

    public boolean delete(Long id) {
        try {
            return webClient.delete()
                    .uri(uriBuilder -> uriBuilder.path("/clientes/{id}").build(id))
                    .exchangeToMono(response -> Mono.just(response.statusCode().is2xxSuccessful()))
                    .block();
        } catch (Exception e) {
            throw new ApiClientException("Failed to call delete", e);
        }
    }

    private <T> Mono<Optional<T>> mapToOptional(ClientResponse response, Class<T> clazz) {
        if (response.statusCode().equals(HttpStatus.NOT_FOUND)) {
            return Mono.just(Optional.empty());
        }
        if (response.statusCode().is2xxSuccessful()) {
            return response.bodyToMono(clazz).map(Optional::ofNullable);
        }
        return response.createException().flatMap(Mono::error);
    }
}
