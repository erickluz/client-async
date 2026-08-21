package luz.erick.async.consumer.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import luz.erick.async.consumer.client.ClienteClient;
import luz.erick.async.consumer.dto.ClienteDto;

@Service
public class ClienteServiceImpl implements ClienteService {

    private final ClienteClient clienteClient;

    public ClienteServiceImpl(ClienteClient clienteClient) {
        this.clienteClient = clienteClient;
    }

    @Override
    public List<ClienteDto> findAll() {
        return clienteClient.findAll();
    }

    @Override
    public Optional<ClienteDto> findById(Long id) {
        return clienteClient.findById(id);
    }

    @Override
    public ClienteDto create(ClienteDto dto) {
        return clienteClient.create(dto);
    }

    @Override
    public Optional<ClienteDto> update(Long id, ClienteDto dto) {
        return clienteClient.update(id, dto);
    }

    @Override
    public boolean delete(Long id) {
        return clienteClient.delete(id);
    }
}
