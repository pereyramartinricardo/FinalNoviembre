package com.unlar.biblioexpress.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MaterialResponseDTO {
    private String codigo;
    private String titulo;
    private String tipo;
    private String detalleExtra;
    private boolean disponible;
}
