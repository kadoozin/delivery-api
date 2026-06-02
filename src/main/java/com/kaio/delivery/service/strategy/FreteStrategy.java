package com.kaio.delivery.service.strategy;

import java.math.BigDecimal;

public interface FreteStrategy {
    BigDecimal calcular(BigDecimal valorProdutos);
}
