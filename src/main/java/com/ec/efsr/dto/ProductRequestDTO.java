package com.ec.efsr.dto;

import com.ec.efsr.model.DetailProduct;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
public class ProductRequestDTO implements Serializable {
    private long id;
    @NotBlank(message="El nombre no puede estar vacio")
    @Size(max=100, message="El nombre no puede exceder los 100 caracteres.")

    private String name;
    @NotBlank(message="El nombre no puede estar vacio")
    @Size(max=400, message = "La descripcion del producto no puede exceder los 400 caracteres.")
    private String description;
    @NotNull(message="El precio no puede ser nulo")
    @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser mayor que 0")
    private BigDecimal price;
    @NotBlank(message = "La categoria no puede estar vacia.")
    @Size(max=50, message = "La categoria no puede exceder los 50 caracteres")
    private String category;

    private List<DetailProduct> detalleProducto = new ArrayList<>();

    public ProductRequestDTO(long id, String name, String description, BigDecimal price, String category) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
    }
}
