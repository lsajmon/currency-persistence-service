package pl.szlify.currency_persistence_service.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pl.szlify.currency_persistence_service.entity.CurrencyRates;
import pl.szlify.currency_persistence_service.model.CurrencyRatesDto;
import pl.szlify.currency_persistence_service.repository.CurrencyRatesRepository;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class CurrencyRateServiceTest {

    @Mock
    private CurrencyRatesRepository currencyRatesRepository;

    @InjectMocks
    private CurrencyRateService currencyRateService;

    @Test
    void shouldMapDtoAndSaveEntity() {
        // given
        CurrencyRatesDto dto = new CurrencyRatesDto();
        dto.setCurrency("US Dollar");
        dto.setCode("USD");
        dto.setBid(BigDecimal.valueOf(3.6));
        dto.setAsk(BigDecimal.valueOf(3.8));

        // when
        currencyRateService.saveToDatabase(dto);

        // then
        ArgumentCaptor<CurrencyRates> captor = ArgumentCaptor.forClass(CurrencyRates.class);
        verify(currencyRatesRepository).save(captor.capture());

        CurrencyRates saved = captor.getValue();
        assertThat(saved.getId()).isZero();
        assertThat(saved.getCurrency()).isEqualTo("US Dollar");
        assertThat(saved.getCode()).isEqualTo("USD");
        assertThat(saved.getBid()).isEqualByComparingTo("3.6");
        assertThat(saved.getAsk()).isEqualByComparingTo("3.8");
    }
}