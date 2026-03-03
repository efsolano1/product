package com.ec.efsr.service.impl;

import com.ec.efsr.dto.GenericResponseDto;
import com.ec.efsr.dto.ProductRequestDTO;
import com.ec.efsr.dto.ProductResponseDTO;
import com.ec.efsr.mapper.ProductMapper;
import com.ec.efsr.model.Product;
import com.ec.efsr.repository.ProductRepository;
import com.ec.efsr.service.IProductService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class ProductService implements IProductService {
    private final ProductRepository productoRepository;

    public ProductService(ProductRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Override
    public Page<ProductResponseDTO> findAllProducts(Pageable pageable) {
        Page<Product> productoPage = productoRepository.findAll(pageable);
        List<ProductResponseDTO> productosDTOs = productoPage.getContent().stream()
                .map(ProductMapper::productToProductResponseDto)
                .collect(Collectors.toList());
        return new PageImpl<>(productosDTOs, pageable, productoPage.getTotalElements());
    }

    @Override
    public Optional<ProductResponseDTO> findProductById(Long id) {
        return productoRepository.findById(id)
                .map(ProductMapper::productToProductResponseDto)
                .or(() -> {
                    throw new RuntimeException("Producto no encontrado con ID: " + id);
                });
    }

    @Override
    public ProductResponseDTO saveProduct(ProductRequestDTO productoDto) {
        return Optional.of(productoRepository.save(ProductMapper.productRequestDtoToProduct(productoDto)))
                .map(ProductMapper::productToProductResponseDto)
                .orElseThrow(() -> new RuntimeException("No se pudo guardar el producto"));
    }

    @Override
    public ProductResponseDTO updateProduct(ProductRequestDTO productoDto) {
        productoRepository.findById(productoDto.getId())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + productoDto.getId()));

        return Optional.of(productoRepository.save(ProductMapper.productRequestDtoToProduct(productoDto)))
                .map(ProductMapper::productToProductResponseDto)
                .orElseThrow(() -> new RuntimeException("No se pudo actualizar el producto"));
    }

    @Override
    public GenericResponseDto deleteProduct(Long id) {
        productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + id));
        productoRepository.deleteById(id);
        return new GenericResponseDto("Producto eliminado");
    }
}
