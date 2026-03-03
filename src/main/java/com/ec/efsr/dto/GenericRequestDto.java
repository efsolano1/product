package com.ec.efsr.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serializable;

@Data
@AllArgsConstructor
public class GenericRequestDto implements Serializable {

    @NotNull(message = "value cannot be null")
    private String message;
}
