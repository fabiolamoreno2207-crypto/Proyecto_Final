package edu.unam.practica_uno.system.model.dto.ticket;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TicketDTO {
    private Long id_ticket;

    private Long cliente;

    private LocalDate fecha;

    @Override
    public String toString() {
        return "Venta{" +
                ", id_ticket=" + id_ticket +
                ", fecha=" + fecha +

                '}';
    }
}
