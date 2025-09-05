package pl.szlify.currency_persistence_service.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CurrencyRates {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private int id;
    private String currency;
    private String code;
    private BigDecimal bid;

    private BigDecimal ask;

}
