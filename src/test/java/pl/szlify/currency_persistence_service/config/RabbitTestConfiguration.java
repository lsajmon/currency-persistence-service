package pl.szlify.currency_persistence_service.config;

import org.springframework.amqp.core.Queue;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

@TestConfiguration
public class RabbitTestConfiguration {

    @Bean
    public Queue ratesQueue() {
        return new Queue("rates_queue", true);
    }
}