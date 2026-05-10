package edu.unam.practica_uno.auth.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserInfoRoleDTO {
    private Long usrId;
    private String usrRoleName;
}
