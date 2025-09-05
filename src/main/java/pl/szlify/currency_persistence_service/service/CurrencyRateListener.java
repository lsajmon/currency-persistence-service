package pl.szlify.currency_persistence_service.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
import pl.szlify.currency_persistence_service.model.CurrencyRatesDto;

@Service
@RequiredArgsConstructor
@Slf4j
public class CurrencyRateListener {

    private final CurrencyRateService currencyRateService;

    @RabbitListener(queues = "${rabbit.rates-queue-name}")
    public void handleCurrencyRates(CurrencyRatesDto currencyRatesDto){
        log.info("Currency rates: {}" , currencyRatesDto);
        currencyRateService.saveToDatabase(currencyRatesDto);
        log.info("Currency rates saved succesfully");
    }
}
