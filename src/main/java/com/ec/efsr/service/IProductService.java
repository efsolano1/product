package com.ec.efsr.service;

import com.ec.efsr.dto.GenericResponseDto;
import com.ec.efsr.dto.ProductRequestDTO;
import com.ec.efsr.dto.ProductResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface IProductService {
    Page<ProductResponseDTO> findAllProducts(Pageable pageable);
    Optional<ProductResponseDTO> findProductById(Long id);
    ProductResponseDTO saveProduct(ProductRequestDTO productoDto);
    ProductResponseDTO updateProduct(ProductRequestDTO productoDto);
    GenericResponseDto deleteProduct(Long id);
}
