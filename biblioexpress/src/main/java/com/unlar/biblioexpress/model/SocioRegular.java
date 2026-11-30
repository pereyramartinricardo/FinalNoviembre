package com.unlar.biblioexpress.model;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public class SocioRegular extends Socio {

    public SocioRegular(int id, String nombre, String dni) {
        super(id, nombre, dni);
    }

    @Override
    public double aplicarBeneficio(double monto) {
        return monto;
    }
}
