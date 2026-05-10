package edu.unam.practica_uno.system.model.dto.ticket;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TicketBusquedaFechaDTO {
    private LocalDate fechaUno;
    private LocalDate fechaDos;
}
