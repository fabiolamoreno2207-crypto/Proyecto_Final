package edu.unam.practica_uno.system.model.dto.usuario;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UsuarioBusquedaDTO {
    private Long id_usuario;
    private String nombre;
}
