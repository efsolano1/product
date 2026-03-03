package com.ec.efsr.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
public class ClientRequestDTO implements Serializable {
    private long id;
    @NotBlank(message = "El nombre no puede estar vacio")
    @Size(min=2,max = 100, message="El nombre debe tener entre 2 y 100 caracteres.")
    private String name;

    @NotBlank(message="El apellido no puede estar vacio")
    @Size(min=2, max= 100, message = "El apellido debe tener en 2 y 50 caracteres")
    private String lastName;

    @NotBlank(message = "El email no puede estar  vacio")
    @Email(message="El formato del email no es valido")
    @Column(nullable=false, unique=true,length = 100)
    private String email;

    @Size(max=20, message = "EL teléfono no puede exceder los 20 caracteres")
    @Column(length = 20)
    private String phone;

    @NotBlank(message = "La direccion no puede estar vacia")
    @Size(max=255, message="La direccion no puede exceder los 255 caracteres.")
    private String address;
}
