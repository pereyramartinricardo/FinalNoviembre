package com.unlar.biblioexpress.strategy;

import org.springframework.stereotype.Component;

@Component("CAMPANIA")
public class MultaCampania implements MultaStrategy {
    @Override
    public double calcular(int diasAtraso) {
        return diasAtraso * 60.0;
    }
}
