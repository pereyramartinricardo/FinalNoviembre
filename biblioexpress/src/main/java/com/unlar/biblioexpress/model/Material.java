package com.unlar.biblioexpress.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "codigo")
@ToString
public abstract class Material {
    private String codigo;
    private String titulo;
    private boolean disponible;
}
