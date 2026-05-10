package edu.unam.practica_uno.auth.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "fix_role")
public class UserInfoRole {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "usr_id", columnDefinition = "bigint", nullable = false, updatable = false)
    private Long usrId;
    @Column(name = "usr_role_name", columnDefinition = "varchar(30)", length = 30, nullable = false)
    private String usrRoleName;

    // Relación inversa: un rol puede tener muchos usuarios
    @OneToMany(mappedBy = "role")
    private Set<UserInfo> users = new HashSet<>();
}
