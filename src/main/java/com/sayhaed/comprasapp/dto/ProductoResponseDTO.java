package com.sayhaed.comprasapp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter @Getter
public class ProductoResponseDTO {
    private Integer id;

    private String nombre;

    private String descripcion = "Sin descripción";

    private Double precio;
}

