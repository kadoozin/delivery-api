package com.kaio.delivery.service.strategy;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class FreteMotoStrategy implements FreteStrategy {

    private static final BigDecimal TAXA_FIXA = new BigDecimal("5.00");
    private static final BigDecimal PERCENTUAL = new BigDecimal("0.03");

    @Override
    public BigDecimal calcular(BigDecimal valorProdutos) {
        BigDecimal percentual = valorProdutos.multiply(PERCENTUAL);
        return TAXA_FIXA.add(percentual).setScale(2, RoundingMode.HALF_UP);
    }
}
