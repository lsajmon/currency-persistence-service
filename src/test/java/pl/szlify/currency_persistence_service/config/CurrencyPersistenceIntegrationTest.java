package pl.szlify.currency_persistence_service.config;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.RabbitMQContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import pl.szlify.currency_persistence_service.entity.CurrencyRates;
import pl.szlify.currency_persistence_service.model.CurrencyRatesDto;
import pl.szlify.currency_persistence_service.repository.CurrencyRatesRepository;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.awaitility.Awaitility.await;

@SpringBootTest
@ActiveProfiles("test")
@Import(RabbitTestConfiguration.class)
@Testcontainers
public class CurrencyPersistenceIntegrationTest {

    @Container
    static final RabbitMQContainer rabbit = new RabbitMQContainer("rabbitmq:3.11-management");



    @DynamicPropertySource
    static void registerProps(DynamicPropertyRegistry registry) {
        rabbit.start();
        // Rabbit -> łącz z kontenerem, nie localhost
        registry.add("spring.rabbitmq.host", rabbit::getHost);
        registry.add("spring.rabbitmq.port", rabbit::getAmqpPort);
        registry.add("spring.rabbitmq.username", rabbit::getAdminUsername);
        registry.add("spring.rabbitmq.password", rabbit::getAdminPassword);


    }

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Autowired
    private CurrencyRatesRepository currencyRatesRepository;


    @Test
    void shouldConsumeFromQueueAndPersistToDb() {
        // given
        CurrencyRatesDto dto = new CurrencyRatesDto();
        dto.setCurrency("Euro");
        dto.setCode("EUR");
        dto.setBid(new BigDecimal("4.2345"));
        dto.setAsk(new BigDecimal("4.3456"));

        // when
        rabbitTemplate.convertAndSend("rates_queue", dto);

        // then
        await().atMost(Duration.ofSeconds(10)).untilAsserted(() -> {
            List<CurrencyRates> all = currencyRatesRepository.findAll();
            assertThat(all).hasSize(1);
            CurrencyRates saved = all.get(0);
            assertThat(saved.getCurrency()).isEqualTo("Euro");
            assertThat(saved.getCode()).isEqualTo("EUR");
            assertThat(saved.getBid()).isEqualByComparingTo("4.2345");
            assertThat(saved.getAsk()).isEqualByComparingTo("4.3456");
        });
    }
}