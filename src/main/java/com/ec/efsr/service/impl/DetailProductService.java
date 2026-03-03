package com.ec.efsr.service.impl;

import com.ec.efsr.dto.DetailProductRequestDTO;
import com.ec.efsr.dto.DetailProductResponseDTO;
import com.ec.efsr.dto.GenericResponseDto;
import com.ec.efsr.mapper.DetailProductMapper;
import com.ec.efsr.model.DetailProduct;
import com.ec.efsr.repository.DetailProductRepository;
import com.ec.efsr.service.IDetailProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class DetailProductService implements IDetailProductService {
    private final DetailProductRepository detalleProductoRepository;

    public DetailProductService(DetailProductRepository detalleProductoRepository) {
        this.detalleProductoRepository = detalleProductoRepository;
    }

    @Override
    public Page<DetailProductResponseDTO> findAllDetailProducts(Pageable pageable) {
        Page<DetailProduct> detalleProductosPage = detalleProductoRepository.findAll(pageable);
        List<DetailProductResponseDTO> detalleProductoDTOs = detalleProductosPage.getContent().stream()
                .map(DetailProductMapper::detailProductToDetailProductResponseDto)
                .collect(Collectors.toList());
        return new PageImpl<>(detalleProductoDTOs, pageable, detalleProductosPage.getTotalElements());
    }

    @Override
    public Optional<DetailProductResponseDTO> findDetailProductById(Long id) {
        return detalleProductoRepository.findById(id)
                .map(DetailProductMapper::detailProductToDetailProductResponseDto)
                .or(() -> {
                    throw new RuntimeException("DetalleProducto no encontrado con ID: " + id);
                });
    }

    @Override
    public DetailProductResponseDTO saveDetailProduct(DetailProductRequestDTO detalleProductoDto) {
        return Optional.of(detalleProductoRepository.save(DetailProductMapper.detailProductRequestDtoToDetailProduct(detalleProductoDto)))
                .map(DetailProductMapper::detailProductToDetailProductResponseDto)
                .orElseThrow(() -> new RuntimeException("Error al guardar el detalleProducto"));
    }

    @Override
    public DetailProductResponseDTO updateDetailProduct(DetailProductRequestDTO detalleProductoDto) {
        detalleProductoRepository.findById(detalleProductoDto.getId())
                .orElseThrow(() -> new RuntimeException("DetalleProducto no encontrado con ID: " + detalleProductoDto.getId()));
        return Optional.of(detalleProductoRepository.save(DetailProductMapper.detailProductRequestDtoToDetailProduct(detalleProductoDto)))
                .map(DetailProductMapper::detailProductToDetailProductResponseDto)
                .orElseThrow(() -> new RuntimeException("Errorº al actualizar el detalleProducto"));
    }

    @Override
    public GenericResponseDto deleteDetailProduct(Long id) {
        detalleProductoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("DetalleProducto no encontrado con ID: " + id));
        detalleProductoRepository.deleteById(id);
        return new GenericResponseDto("DetalleProducto eliminado");
    }
}
