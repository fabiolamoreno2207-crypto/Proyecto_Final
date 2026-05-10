package edu.unam.practica_uno.system.model.dto.producto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductoBusquedaDTO {
    private Long id_producto;
    private String nombre;
}
