package edu.unam.practica_uno.auth.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "fix_user")
public class UserInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "use_id", columnDefinition = "bigint", nullable = false, updatable = false)
    private Long useId;
    @Column(name = "use_name", columnDefinition = "varchar(60)", length = 20, nullable = false)
    private String useName;
    @Column(name = "use_email", columnDefinition = "varchar(45)", length = 45, nullable = false, unique = true)
    private String useEmail;
    @Column(name = "use_passwd", columnDefinition = "varchar(64)", length = 64, nullable = false)
    private String usePasswd;

    // Relación: cada usuario tiene un rol
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "usr_id", nullable = false) // FK hacia fix_role
    private UserInfoRole role;
}
