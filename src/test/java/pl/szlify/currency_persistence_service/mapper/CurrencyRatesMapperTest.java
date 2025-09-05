package pl.szlify.currency_persistence_service.mapper;

import org.junit.jupiter.api.Test;
import pl.szlify.currency_persistence_service.entity.CurrencyRates;
import pl.szlify.currency_persistence_service.model.CurrencyRatesDto;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

public class CurrencyRatesMapperTest {

    @Test
    void shouldMapDtoToEntity() {
        // given
        CurrencyRatesDto dto = new CurrencyRatesDto();
        dto.setCurrency("Euro");
        dto.setCode("EUR");
        dto.setBid(BigDecimal.valueOf(4.2));
        dto.setAsk(BigDecimal.valueOf(4.3));

        // when
        CurrencyRates entity = CurrencyRatesMapper.mapToEntity(dto);

        // then
        assertThat(entity.getId()).isZero();
        assertThat(entity.getCurrency()).isEqualTo("Euro");
        assertThat(entity.getCode()).isEqualTo("EUR");
        assertThat(entity.getBid()).isEqualByComparingTo("4.2");
        assertThat(entity.getAsk()).isEqualByComparingTo("4.3");
    }
}