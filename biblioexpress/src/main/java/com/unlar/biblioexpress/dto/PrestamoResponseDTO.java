package com.unlar.biblioexpress.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PrestamoResponseDTO {
    private String mensaje;
    private String codigoMaterial;
    private String nombreSocio;
    private double multaFinal;
}
