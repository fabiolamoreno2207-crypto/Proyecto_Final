package edu.unam.practica_uno.auth.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserInfoDTO {
    private Long useId;
    private String useName;
    private String useEmail;
    private String usePasswd;

    // Relación: un usuario tiene un solo rol
    private UserInfoRoleDTO role;
}
