package luz.erick.async.consumer.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public record ClienteDto(Long id, String nome, String email) {
    @JsonCreator
    public ClienteDto(@JsonProperty("id") Long id,
                      @JsonProperty("nome") String nome,
                      @JsonProperty("email") String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }
}
