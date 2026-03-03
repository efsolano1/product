package com.ec.efsr.dto;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serializable;

@Data
@AllArgsConstructor
public class DetailProductResponseDTO implements Serializable {
    private long id;

    private String size;

    private String color;

    private Integer stock;

    private long idProduct;
}
