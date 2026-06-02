package com.kaio.delivery.service.strategy;

import com.kaio.delivery.model.TipoEntregador;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class FreteContext {

    private final FreteMotoStrategy freteMotoStrategy;
    private final FreteBicicletaStrategy freteBicicletaStrategy;
    private final FreteCarroStrategy freteCarroStrategy;

    public FreteContext(FreteMotoStrategy freteMotoStrategy,
                        FreteBicicletaStrategy freteBicicletaStrategy,
                        FreteCarroStrategy freteCarroStrategy) {
        this.freteMotoStrategy = freteMotoStrategy;
        this.freteBicicletaStrategy = freteBicicletaStrategy;
        this.freteCarroStrategy = freteCarroStrategy;
    }

    public BigDecimal calcularFrete(TipoEntregador tipo, BigDecimal valorProdutos) {
        FreteStrategy strategy = switch (tipo) {
            case MOTO -> freteMotoStrategy;
            case BICICLETA -> freteBicicletaStrategy;
            case CARRO -> freteCarroStrategy;
        };
        return strategy.calcular(valorProdutos);
    }
}
