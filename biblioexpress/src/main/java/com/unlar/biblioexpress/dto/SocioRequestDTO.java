package com.unlar.biblioexpress.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SocioRequestDTO {
    private int id;
    private String nombre;
    private String dni;
    private boolean premium;
}
