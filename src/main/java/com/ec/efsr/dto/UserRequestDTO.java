package com.ec.efsr.dto;

import com.ec.efsr.model.Role;
import jakarta.persistence.Column;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
public class UserRequestDTO implements Serializable {
    private long id;
    @NotNull(message = "firstName cannot be null")
    @Pattern(regexp = "^[a-zA-ZÁÉÍÓÚáéíóúñÑ ]+$", message = "Incorrect firstName format")
    @Size(min = 4, max = 50, message = "Incorrect firstName length")
    private String firstName;

    @NotNull(message = "lastName cannot be null")
    @Pattern(regexp = "^[a-zA-ZÁÉÍÓÚáéíóúñÑ ]+$", message = "Incorrect lastName format")
    @Size(min = 4, max = 50, message = "Incorrect lastName length")
    private String lastName;

    @NotNull(message = "email cannot be null")
    @Email( message = "Invalid email")
    private String email;

    @NotBlank(message="El username no puede estar vacio.")
    @Size(min=3, max=50, message="El username debe tener entre 3 y 50 caracteres.")
    @Column(nullable=false, unique=true)
    private String username;

    @NotBlank(message="El password no puede estar vacio")
    @Size(max=20)
    private String password;

    @NotBlank(message="El rol no puede estar vacio.")
    @Size(max=20)
    private Role rol;
}
