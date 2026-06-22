package com.rushi.taskmanager.user;

import com.rushi.taskmanager.common.audit.AuditableEntity;
import jakarta.persistence.*;
import lombok.*;

@Getter
@NoArgsConstructor
@Builder
@AllArgsConstructor
@Entity
public class UserEntity extends AuditableEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Setter
    private String name;
    @Setter
    @Column(nullable = false, unique = true)
    private String email;
    @Setter
    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;
}
