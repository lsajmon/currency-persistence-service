package pl.szlify.currency_persistence_service.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pl.szlify.currency_persistence_service.model.CurrencyRatesDto;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class CurrencyRateListenerTest {

    @Mock
    private CurrencyRateService currencyRateService;

    @InjectMocks
    private CurrencyRateListener currencyRateListener;

    @Test
    void shouldDelegateToService() {
        // given
        CurrencyRatesDto dto = new CurrencyRatesDto();

        // when
        currencyRateListener.handleCurrencyRates(dto);

        // then
        verify(currencyRateService, times(1)).saveToDatabase(dto);
    }
}