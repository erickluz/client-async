package luz.erick.async.consumer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import luz.erick.async.consumer.config.AsyncServiceProperties;

@SpringBootApplication
@EnableConfigurationProperties(AsyncServiceProperties.class)
public class AsyncConsumerApplication {
    public static void main(String[] args) {
        SpringApplication.run(AsyncConsumerApplication.class, args);
    }
}
