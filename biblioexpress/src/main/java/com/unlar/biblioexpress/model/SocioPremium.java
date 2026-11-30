package com.unlar.biblioexpress.model;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class SocioPremium extends Socio {

    public SocioPremium(int id, String nombre, String dni) {
        super(id, nombre, dni);
    }

    @Override
    public double aplicarBeneficio(double monto) {
        return monto * 0.50;
    }
}
