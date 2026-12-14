package com.Bibblioexpress.Biblioexpress.strategy;

public class MultaFinDeSemana implements MultaStrategy {

    @Override
    public double calcular(int diasAtraso) {
        if (diasAtraso <= 0) {
            return 0.0;
        }
        return (diasAtraso * 100.0) + 200.0;
    }
}