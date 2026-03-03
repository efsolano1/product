package com.ec.efsr.service;
import com.ec.efsr.dto.DetailProductRequestDTO;
import com.ec.efsr.dto.DetailProductResponseDTO;
import com.ec.efsr.dto.GenericResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface IDetailProductService {
    Page<DetailProductResponseDTO> findAllDetailProducts(Pageable pageable);
    Optional<DetailProductResponseDTO> findDetailProductById(Long id);
    DetailProductResponseDTO saveDetailProduct(DetailProductRequestDTO detalleProductoDto);
    DetailProductResponseDTO updateDetailProduct(DetailProductRequestDTO detalleProductoDto);
    GenericResponseDto deleteDetailProduct(Long id);
}
