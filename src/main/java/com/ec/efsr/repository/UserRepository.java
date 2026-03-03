package com.ec.efsr.repository;


import com.ec.efsr.dto.UserResponseDTO;
import com.ec.efsr.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<UserResponseDTO> findByUsernameIgnoreCase(String username);

    Optional<User> findByEmail(String email);

}
