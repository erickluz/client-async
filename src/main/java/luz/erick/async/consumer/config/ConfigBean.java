package luz.erick.async.consumer.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class ConfigBean {

    @Bean
    RestClient restClient(RestClient.Builder builder){
        return builder
            .baseUrl("http://localhost:8081")
            .build();
    }
}
