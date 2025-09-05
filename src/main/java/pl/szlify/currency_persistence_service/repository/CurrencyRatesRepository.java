package pl.szlify.currency_persistence_service.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import pl.szlify.currency_persistence_service.entity.CurrencyRates;

public interface CurrencyRatesRepository extends JpaRepository<CurrencyRates, Integer> {

}
