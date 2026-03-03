package com.ec.efsr.service.impl;

import com.ec.efsr.dto.GenericResponseDto;
import com.ec.efsr.dto.UserRequestDTO;
import com.ec.efsr.dto.UserResponseDTO;
import com.ec.efsr.mapper.UserMapper;
import com.ec.efsr.model.Role;
import com.ec.efsr.model.User;
import com.ec.efsr.repository.RoleRepository;
import com.ec.efsr.repository.UserRepository;
import com.ec.efsr.service.IUserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

public class UserService implements IUserService {
    private final UserRepository usuarioRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository usuarioRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }
    @Override
    public Page<UserResponseDTO> findAllUsers(Pageable pageable) {
        Page<User> usuariosPage = usuarioRepository.findAll(pageable);
        List<UserResponseDTO> usuarioDTOs = usuariosPage.getContent().stream()
                .map(UserMapper::userToUserResponseDTO)
                .collect(Collectors.toList());
        return new PageImpl<>(usuarioDTOs, pageable, usuariosPage.getTotalElements());
    }

    @Override
    public Optional<UserResponseDTO> findUserById(Long id) {
        return usuarioRepository.findById(id)
                .map(UserMapper::userToUserResponseDTO)
                .or(() -> {
                    throw new RuntimeException("Usuario no encontrado con id: " + id);
                });
    }

    @Override
    public UserResponseDTO saveUser(UserRequestDTO usuarioDto) {
        return saveUserGeneral(usuarioDto);
    }

    @Override
    public UserResponseDTO updateUser(UserRequestDTO usuarioDto) {
        usuarioRepository.findById(usuarioDto.getId())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + usuarioDto.getId()));
        return saveUserGeneral(usuarioDto);
    }

    @Override
    public GenericResponseDto deleteUser(Long id) {
        usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + id));
        usuarioRepository.deleteById(id);
        return new GenericResponseDto("Usuairio eliminado");
    }

    public UserResponseDTO saveUserGeneral(UserRequestDTO user) {
        Role role = roleRepository.findById(user.getRol().getRoleId())
                .orElseThrow(() -> new RuntimeException("Role not found with id: " + user.getRol().getRoleId()));

        usuarioRepository.findByUsernameIgnoreCase(user.getUsername())
                .ifPresent(existingUser -> {
                    if (Objects.equals(existingUser.getId(), user.getId())) {
                        throw new RuntimeException("username not available");
                    }
                });

        usuarioRepository.findByEmail(user.getEmail())
                .ifPresent(existingUser -> {
                    ;
                    if (Objects.equals(existingUser.getId(), user.getId())) {
                        throw new RuntimeException("email not available");
                    }
                });

        User userEntity = UserMapper.userRequestDTOToUser(user);
        userEntity.setRole(role);
        userEntity.setPassword(passwordEncoder.encode(user.getPassword()));
        User userSaved = usuarioRepository.save(userEntity);

        return UserMapper.userToUserResponseDTO(userSaved);
    }
}
