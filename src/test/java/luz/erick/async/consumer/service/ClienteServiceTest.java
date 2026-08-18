package luz.erick.async.consumer.service;

import luz.erick.async.consumer.client.ClienteClient;
import luz.erick.async.consumer.dto.ClienteDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

public class ClienteServiceTest {

    @Mock
    private ClienteClient client;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void exampleMockingClient() {
        when(client.findAll()).thenReturn(List.of(new ClienteDto(1L, "Alice", "a@x.com")));

        var list = client.findAll();
        assertNotNull(list);
        assertEquals(1, list.size());
        assertEquals("Alice", list.get(0).nome());
    }

    @Test
    void exampleFindById() {
        when(client.findById(1L)).thenReturn(Optional.of(new ClienteDto(1L, "Bob", "b@x.com")));

        Optional<ClienteDto> maybe = client.findById(1L);
        assertTrue(maybe.isPresent());
        assertEquals("Bob", maybe.get().nome());
    }
}
