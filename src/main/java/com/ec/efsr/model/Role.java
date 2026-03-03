package com.ec.efsr.model;

import com.ec.efsr.utils.enums.DataStateEnum;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;

@Entity
@Table(name = "roles")
@Data
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
public class Role implements GrantedAuthority {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "role_id", nullable = false)
    private Long roleId;

    @Column(nullable = false, unique = true)
    private String role;

    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DataStateEnum status;

    @Override
    public String getAuthority() {
        return role;
    }

    public Role(Long id){
        this.roleId = id;

    }
}
