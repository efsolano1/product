package com.ec.efsr.mapper;

import com.ec.efsr.dto.ProductRequestDTO;
import com.ec.efsr.dto.ProductResponseDTO;
import com.ec.efsr.model.Product;


public class ProductMapper {
    public static ProductResponseDTO productToProductResponseDto(Product producto){
        if(producto == null){
            return null;
        }
        ProductResponseDTO productoResponseDTO = new ProductResponseDTO(
                producto.getId(),
                producto.getName(),
                producto.getDescription(),
                producto.getPrice(),
                producto.getCategory()
        );
        return productoResponseDTO;
    }

    public static Product productRequestDtoToProduct(ProductRequestDTO productoDTO){
        if(productoDTO == null){
            return null;
        }
        Product producto = new Product(
                productoDTO.getId(),
                productoDTO.getName(),
                productoDTO.getDescription(),
                productoDTO.getPrice(),
                productoDTO.getCategory(),
                null
        );
        return producto;
    }
}
