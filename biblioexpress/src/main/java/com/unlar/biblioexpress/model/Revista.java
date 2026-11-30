package com.unlar.biblioexpress.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class Revista extends Material {
    private int numeroEdicion;

    public Revista(String codigo, String titulo, boolean disponible, int numeroEdicion) {
        super(codigo, titulo, disponible);
        this.numeroEdicion = numeroEdicion;
    }
}
