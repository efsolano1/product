package com.ec.efsr.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="producto")
@Data
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name ="id_producto")
    private long id;
    private String name;
    private String description;
    private BigDecimal price;
    private String category;
    @OneToMany(mappedBy = "producto", cascade=CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<DetailProduct> detalleProducto = new ArrayList<>();

    public Product(long id) {
        this.id = id;
    }

    public Product(String name, String description, BigDecimal price, String category) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
    }

    public Product(long id, String name, String description, BigDecimal price, String category) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
    }
}
