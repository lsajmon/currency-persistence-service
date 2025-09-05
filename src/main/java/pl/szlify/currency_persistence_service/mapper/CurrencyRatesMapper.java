package pl.szlify.currency_persistence_service.mapper;

import pl.szlify.currency_persistence_service.entity.CurrencyRates;
import pl.szlify.currency_persistence_service.model.CurrencyRatesDto;


public class CurrencyRatesMapper {

    public static CurrencyRates mapToEntity (CurrencyRatesDto currencyRatesDto){
        return CurrencyRates.builder()
                .currency(currencyRatesDto.getCurrency())
                .code(currencyRatesDto.getCode())
                .ask(currencyRatesDto.getAsk())
                .bid(currencyRatesDto.getBid())
                .build();
    }
}
