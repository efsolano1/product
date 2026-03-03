package com.ec.efsr.service;

import com.ec.efsr.dto.ClientRequestDTO;
import com.ec.efsr.dto.ClientResponseDTO;
import com.ec.efsr.dto.GenericResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;

public interface IClientService {
    Page<ClientResponseDTO> findAllClientes(Pageable pageable);
    Optional<ClientResponseDTO> findClienteById(Long id);
    ClientResponseDTO saveCliente(ClientRequestDTO clienteDto);
    ClientResponseDTO updateCliente(ClientRequestDTO clienteDto);
    GenericResponseDto eliminarCliente(Long id);
}
