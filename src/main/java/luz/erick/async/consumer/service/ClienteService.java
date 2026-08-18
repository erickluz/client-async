package luz.erick.async.consumer.service;

import luz.erick.async.consumer.dto.ClienteDto;

import java.util.List;
import java.util.Optional;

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
