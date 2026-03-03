package com.ec.efsr.service;

import com.ec.efsr.dto.GenericResponseDto;
import com.ec.efsr.dto.UserRequestDTO;
import com.ec.efsr.dto.UserResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface IUserService {
    Page<UserResponseDTO> findAllUsers (Pageable pageable);
    Optional<UserResponseDTO> findUserById(Long id);
    UserResponseDTO saveUser(UserRequestDTO usuarioDto);
    UserResponseDTO updateUser(UserRequestDTO usuarioDto);
    GenericResponseDto deleteUser(Long id);
}
