package com.ec.efsr.mapper;


import com.ec.efsr.dto.ClientRequestDTO;
import com.ec.efsr.dto.ClientResponseDTO;
import com.ec.efsr.model.Client;

public class ClientMapper {
    public static ClientResponseDTO clientToClientResponseDto(Client cliente) {
        if(cliente == null){
            return null;
        }
        ClientResponseDTO clienteResponseDTO = new ClientResponseDTO(
                cliente.getId(),
                cliente.getName(),
                cliente.getLastname(),
                cliente.getEmail(),
                cliente.getPhone(),
                cliente.getAddress()
        );
        return clienteResponseDTO;
    }

    public static Client clientRequestDtoToClient(ClientRequestDTO clienteDTO) {
        if(clienteDTO == null){
            return null;
        }
        Client cliente = new Client(
                clienteDTO.getId(),
                clienteDTO.getName(),
                clienteDTO.getLastName(),
                clienteDTO.getEmail(),
                clienteDTO.getPhone(),
                clienteDTO.getAddress()
        );
        return cliente;
    }
}
