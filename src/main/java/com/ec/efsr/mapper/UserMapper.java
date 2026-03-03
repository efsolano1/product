package com.ec.efsr.mapper;

import com.ec.efsr.dto.UserRequestDTO;
import com.ec.efsr.dto.UserResponseDTO;
import com.ec.efsr.model.User;

public class UserMapper {
    public static UserResponseDTO userToUserResponseDTO(User usuario){
        if(usuario == null){
            return null;
        }
        UserResponseDTO usuarioDTO = new UserResponseDTO(
                usuario.getId(),
                usuario.getFirstName(),
                usuario.getLastName(),
                usuario.getEmail(),
                usuario.getUsername(),
                usuario.getPassword(),
                usuario.getRole());
        return usuarioDTO;
    }

    public static User userRequestDTOToUser(UserRequestDTO usuarioDTO){
        if(usuarioDTO == null){
            return null;
        }
        User usuario = new User(usuarioDTO.getId(),
                usuarioDTO.getFirstName(),
                usuarioDTO.getLastName(),
                usuarioDTO.getEmail(),
                usuarioDTO.getUsername(),
                usuarioDTO.getPassword(),
                usuarioDTO.getRol());

        return usuario;
    }
}
