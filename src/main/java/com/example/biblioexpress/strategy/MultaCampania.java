package com.example.biblioexpress.strategy;

import org.springframework.stereotype.Component;

@Component("multaCampania")
public class MultaCampania implements MultaStrategy {
    @Override
    public double calcular(int diasAtraso) {
        if (diasAtraso <= 0) return 0.0;
        return diasAtraso * 60.0;
    }
}