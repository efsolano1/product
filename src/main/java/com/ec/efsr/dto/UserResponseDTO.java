package com.ec.efsr.dto;

import com.ec.efsr.model.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serializable;

@Data
@AllArgsConstructor
public class UserResponseDTO implements Serializable {
    private long id;

    private String firstName;

    private String lastName;

    private String email;

    private String username;

    private String password;

    private Role rol;
}
