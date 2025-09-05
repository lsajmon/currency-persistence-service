//package pl.szlify.currency_persistence_service.service;
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.springframework.amqp.rabbit.core.RabbitTemplate;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.context.annotation.Import;
//import org.springframework.test.context.ActiveProfiles;
//import org.springframework.test.context.DynamicPropertyRegistry;
//import org.springframework.test.context.DynamicPropertySource;
//import org.testcontainers.containers.MySQLContainer;
//import org.testcontainers.containers.RabbitMQContainer;
//import org.testcontainers.junit.jupiter.Container;
//import org.testcontainers.junit.jupiter.Testcontainers;
//import pl.szlify.currency_persistence_service.config.RabbitTestConfiguration;
//import pl.szlify.currency_persistence_service.model.CurrencyRatesDto;
//
//import java.math.BigDecimal;
//
//import static org.assertj.core.api.Assertions.assertThat;
//
//@SpringBootTest
//@ActiveProfiles("test")
//@Import(RabbitTestConfiguration.class)
//@Testcontainers
//public class CurrencyPersistenceTest {
//
//    @Container
//    static final RabbitMQContainer rabbit = new RabbitMQContainer("rabbitmq:3.11-management");
//
//    // JPA jest w kontekście, więc dodajemy też DB, aby nie próbował łączyć się do app.yml
//    @Container
//    static final MySQLContainer<?> mysql = new MySQLContainer<>("mysql:8.0")
//            .withDatabaseName("currencies")
//            .withUsername("test")
//            .withPassword("test");
//
//    @DynamicPropertySource
//    static void registerProps(DynamicPropertyRegistry registry) {
//        registry.add("spring.rabbitmq.host", rabbit::getHost);
//        registry.add("spring.rabbitmq.port", rabbit::getAmqpPort);
//        registry.add("spring.rabbitmq.username", rabbit::getAdminUsername);
//        registry.add("spring.rabbitmq.password", rabbit::getAdminPassword);
//
//        registry.add("spring.datasource.url", mysql::getJdbcUrl);
//        registry.add("spring.datasource.username", mysql::getUsername);
//        registry.add("spring.datasource.password", mysql::getPassword);
//        registry.add("spring.datasource.driver-class-name", mysql::getDriverClassName);
//        registry.add("spring.jpa.hibernate.ddl-auto", () -> "create-drop");
//        registry.add("spring.jpa.database-platform", () -> "org.hibernate.dialect.MySQLDialect");
//    }
//
//    @Autowired
//    private RabbitTemplate rabbitTemplate;
//
//    @BeforeEach
//    void clearQueue() {
//        while (rabbitTemplate.receive("rates_queue") != null) {
//            // drain
//        }
//    }
//
//    @Test
//    void shouldSendCurrencyRatesDto() {
//        CurrencyRatesDto dto = new CurrencyRatesDto();
//        dto.setCurrency("Test Currency");
//        dto.setCode("TST");
//        dto.setBid(BigDecimal.valueOf(1.5));
//        dto.setAsk(BigDecimal.valueOf(2.1));
//
//        rabbitTemplate.convertAndSend("rates_queue", dto);
//
//        CurrencyRatesDto received = (CurrencyRatesDto) rabbitTemplate.receiveAndConvert("rates_queue", 1500);
//        assertThat(received).isNotNull();
//        assertThat(received.getCurrency()).isEqualTo("Test Currency");
//        assertThat(received.getCode()).isEqualTo("TST");
//        assertThat(received.getBid()).isEqualByComparingTo("1.5");
//        assertThat(received.getAsk()).isEqualByComparingTo("2.1");
//    }
//}