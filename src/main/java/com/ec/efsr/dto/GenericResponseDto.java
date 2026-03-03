package com.ec.efsr.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serializable;

@Data
@AllArgsConstructor
public class GenericResponseDto implements Serializable {
    String message;
}
