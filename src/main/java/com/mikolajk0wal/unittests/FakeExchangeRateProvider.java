package com.mikolajk0wal.unittests;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Map;

@Component
class FakeExchangeRateProvider implements ExchangeRateProvider{
    @Override
    public ExchangeRates getExchangeRates() {
        return new ExchangeRates("PLN",
                Map.of("EUR", new BigDecimal("0.25"), "GBP", new BigDecimal("0.20"), "CHF", new BigDecimal("0.22")));
    }
}
