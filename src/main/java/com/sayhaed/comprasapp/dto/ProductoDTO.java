package com.sayhaed.comprasapp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter @Getter
@NoArgsConstructor @AllArgsConstructor
public class ProductoDTO {
    @NotBlank(message = "El nombre del producto es requerido")
    private String nombre;

    private String descripcion = "Sin descripción";

    @NotNull(message = "El precio del producto es requerido")
    @Positive(message = "El precio debe ser mayor a cero")
    private Double precio;
}
