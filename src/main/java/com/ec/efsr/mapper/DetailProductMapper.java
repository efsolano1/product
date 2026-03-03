package com.ec.efsr.mapper;

import com.ec.efsr.dto.DetailProductRequestDTO;
import com.ec.efsr.dto.DetailProductResponseDTO;
import com.ec.efsr.model.DetailProduct;
import com.ec.efsr.model.Product;

public class DetailProductMapper {

    public static DetailProductResponseDTO detailProductToDetailProductResponseDto(DetailProduct detalleProducto) {
        if(detalleProducto == null){
            return null;
        }
        DetailProductResponseDTO detalleProductoDTO = new DetailProductResponseDTO(
                detalleProducto.getId(),
                detalleProducto.getSize(),
                detalleProducto.getColor(),
                detalleProducto.getStock(),
                detalleProducto.getProducto().getId()
        );
        return detalleProductoDTO;
    }

    public static DetailProduct detailProductRequestDtoToDetailProduct(DetailProductRequestDTO detalleProductoDTO) {
        if(detalleProductoDTO == null){
            return null;
        }
        DetailProduct detalleProducto = new DetailProduct(
                detalleProductoDTO.getId(),
                detalleProductoDTO.getSize(),
                detalleProductoDTO.getColor(),
                detalleProductoDTO.getStock(),
                new Product(detalleProductoDTO.getIdProduct())
        );
        return detalleProducto;
    }
}
