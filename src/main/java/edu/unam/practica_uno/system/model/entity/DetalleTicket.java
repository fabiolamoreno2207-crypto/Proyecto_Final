package edu.unam.practica_uno.system.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "detalle_ticket")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DetalleTicket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_detalle;

    @ManyToOne
    @JoinColumn(name = "id_ticket")
    private Ticket ticket;

    @ManyToOne
    @JoinColumn(name = "id_producto")
    private Producto producto;
    private Integer cantidad;

    @Override
    public String toString() {
        return "DetalleTicket{" +
                "id_detalle=" + id_detalle +
                ", producto=" + producto +
                ", cantidad=" + cantidad +
                '}';
    }
}
