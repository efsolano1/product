package com.ec.efsr.dto;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serializable;

@Data
@AllArgsConstructor
public class ClientResponseDTO implements Serializable {
    private long id;

    private String name;

    private String lastName;

    private String email;

    private String phone;

    private String address;
}
