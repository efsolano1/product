package com.ec.efsr.controller;

import com.ec.efsr.dto.UserRequestDTO;
import com.ec.efsr.dto.UserResponseDTO;
import com.ec.efsr.service.IUserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {
    private final IUserService userService;

    public UserController(IUserService userService) {
        this.userService = userService;
    }
@PostMapping
    public ResponseEntity<UserResponseDTO> saveUser(@Valid @RequestBody UserRequestDTO user){
        return  ResponseEntity.status(HttpStatus.CREATED)
                .body(userService.saveUser(user));
}

}
