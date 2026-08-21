package luz.erick.async.consumer.service;

import java.util.List;
import java.util.Optional;

import org.springframework.context.annotation.Bean;

import luz.erick.async.consumer.dto.ClienteDto;

/**
 * Service interface for Cliente operations.
 * NOTE: This is a structural stub. Implement business logic in your own implementation.
 */

public interface ClienteService {
    List<ClienteDto> findAll();

    Optional<ClienteDto> findById(Long id);

    ClienteDto create(ClienteDto dto);

    Optional<ClienteDto> update(Long id, ClienteDto dto);

    boolean delete(Long id);
}
