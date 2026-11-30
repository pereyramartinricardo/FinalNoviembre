package com.unlar.biblioexpress.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "dni")
@ToString
public abstract class Socio {
    private int id;
    private String nombre;
    private String dni;

    public abstract double aplicarBeneficio(double monto);
}
