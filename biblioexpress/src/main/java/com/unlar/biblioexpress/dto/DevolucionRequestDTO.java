package com.unlar.biblioexpress.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DevolucionRequestDTO {
    private String codigoMaterial;
    private int socioId;
    private int diasAtraso;
    private String tipoEstrategia;
}
