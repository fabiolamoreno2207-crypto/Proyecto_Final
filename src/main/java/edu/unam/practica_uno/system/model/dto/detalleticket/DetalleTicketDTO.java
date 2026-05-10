package edu.unam.practica_uno.system.model.dto.detalleticket;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DetalleTicketDTO {
    private String productoNombre;
    private String cantidad;
}
