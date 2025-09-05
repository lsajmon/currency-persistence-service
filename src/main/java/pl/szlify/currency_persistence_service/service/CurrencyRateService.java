package pl.szlify.currency_persistence_service.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pl.szlify.currency_persistence_service.entity.CurrencyRates;
import pl.szlify.currency_persistence_service.mapper.CurrencyRatesMapper;
import pl.szlify.currency_persistence_service.model.CurrencyRatesDto;
import pl.szlify.currency_persistence_service.repository.CurrencyRatesRepository;

@Service
@Slf4j
@RequiredArgsConstructor
public class CurrencyRateService {

    private final CurrencyRatesRepository currencyRatesRepository;

    public void saveToDatabase (CurrencyRatesDto currencyRatesDto){
        CurrencyRates currencyRates = CurrencyRatesMapper.mapToEntity(currencyRatesDto);
        currencyRatesRepository.save(currencyRates);
    }
}
