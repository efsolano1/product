package com.ec.efsr.service.impl;

import com.ec.efsr.dto.ClientRequestDTO;
import com.ec.efsr.dto.ClientResponseDTO;
import com.ec.efsr.dto.GenericResponseDto;
import com.ec.efsr.mapper.ClientMapper;
import com.ec.efsr.model.Client;
import com.ec.efsr.repository.ClientRepository;
import com.ec.efsr.service.IClientService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

public class ClientService implements IClientService {
    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @Override
    public Page<ClientResponseDTO> findAllClientes(Pageable pageable) {
        Page<Client> clientes = clientRepository.findAll(pageable);
        List<ClientResponseDTO> detalleProductoDTOs = clientes.getContent().stream()
                .map(ClientMapper::clientToClientResponseDto)
                .collect(Collectors.toList());
        return new PageImpl<>(detalleProductoDTOs, pageable, clientes.getTotalElements());
    }

    @Override
    public Optional<ClientResponseDTO> findClienteById(Long id) {
        return clientRepository.findById(id)
                .map(ClientMapper::clientToClientResponseDto)
                .or(() -> {
                    throw new RuntimeException("Cliente no encontrado con ID: " + id);
                });
    }

    @Override
    public ClientResponseDTO saveCliente(ClientRequestDTO clienteDto) {
        return saveClient(clienteDto);

    }

    @Override
    public ClientResponseDTO updateCliente(ClientRequestDTO clienteDto) {
        clientRepository.findById(clienteDto.getId())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID: " + clienteDto.getId()));
        return saveClient(clienteDto);
    }

    @Override
    public GenericResponseDto eliminarCliente(Long id) {
        clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID: " + id));
        clientRepository.deleteById(id);
        return new GenericResponseDto("Cliente eliminado");
    }

    public ClientResponseDTO saveClient(ClientRequestDTO client) {
        clientRepository.findByEmail(client.getEmail())
                .ifPresent(existingRecord -> {
                    if(!Objects.equals(existingRecord.getId(), client.getId())) {
                        throw new RuntimeException("Client email already exists");
                    }
                });

        Client clientEntity = ClientMapper.clientRequestDtoToClient(client);
        Client savedClient = clientRepository.save(clientEntity);

        return ClientMapper.clientToClientResponseDto(savedClient);
    }
}
