package edu.unam.practica_uno.system.model.dto.producto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AsignacionParteDTO {
    private Long id_asignacion;
    private Long id_producto;
    private Long id_parte;
    private Integer cantidad;
}
