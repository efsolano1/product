package com.ec.efsr.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
public class DetailProductRequestDTO implements Serializable {
    private long id;
    @NotBlank(message="La talla no puede estar vacia")
    @Size(max=50, message="La talla no debe exceder los 50 caracteres.")
    private String size;

    @NotBlank(message="El color no debe estar vacio.")
    @Size(max=30, message="El color no debe exceder los 30 caracteres.")
    private String color;

    @NotNull(message="EL stock no puede ser nulo.")
    @Min(value=0, message="El valor no puede ser negativo")
    private Integer stock;

    private long idProduct;
}
