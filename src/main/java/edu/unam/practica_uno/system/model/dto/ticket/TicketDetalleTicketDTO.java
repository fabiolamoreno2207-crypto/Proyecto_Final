package edu.unam.practica_uno.system.model.dto.ticket;


import edu.unam.practica_uno.system.model.dto.detalleticket.DetalleTicketDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TicketDetalleTicketDTO {
    private String fecha;
    private List<DetalleTicketDTO> detalle;
    private String cliente;
}
