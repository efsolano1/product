package com.ec.efsr.dto;

import com.ec.efsr.model.DetailProduct;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponseDTO implements Serializable {
    private long id;

    private String name;

    private String description;

    private BigDecimal price;

    private String category;

    private List<DetailProduct> detalleProducto = new ArrayList<>();

    public ProductResponseDTO(long id, String name, String description, BigDecimal price, String category) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
    }
}
