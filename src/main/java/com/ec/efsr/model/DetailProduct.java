package com.ec.efsr.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name="detalle_productos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
public class DetailProduct {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name ="id_detalleProducto")
    private long id;
    private String size;
    private String color;
    private Integer stock;
    @JoinColumn(name="id_producto", referencedColumnName = "id_producto", nullable = false)
    @ManyToOne
    @JsonBackReference
    private Product producto;

    public DetailProduct(String size, String color, Integer stock, Product producto) {
        this.size = size;
        this.color = color;
        this.stock = stock;
        this.producto = producto;
    }
}
