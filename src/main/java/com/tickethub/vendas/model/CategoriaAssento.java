package com.tickethub.vendas.model;

public enum CategoriaAssento {


    PISTA(1.0),
    VIP(2.5),
    CAMAROTE(4.0),
    BALCAO(1.5);

    private final double multiplicador;

    CategoriaAssento(double multiplicador) {
        this.multiplicador = multiplicador;
    }
    public double getMultiplicador() {
        return multiplicador;
    }

}
