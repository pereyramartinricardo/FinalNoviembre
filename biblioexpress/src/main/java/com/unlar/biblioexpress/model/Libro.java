package com.unlar.biblioexpress.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class Libro extends Material {
    private String autor;

    public Libro(String codigo, String titulo, boolean disponible, String autor) {
        super(codigo, titulo, disponible);
        this.autor = autor;
    }
}
