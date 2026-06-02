package com.kaio.delivery.service.strategy;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;


@Component
public class FreteBicicletaStrategy implements FreteStrategy {

    private static final BigDecimal TAXA_FIXA = new BigDecimal("3.00");

    @Override
    public BigDecimal calcular(BigDecimal valorProdutos) {
        return TAXA_FIXA.setScale(2, RoundingMode.HALF_UP);
    }
}
