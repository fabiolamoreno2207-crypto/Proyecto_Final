package edu.unam.practica_uno.system.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "ticket")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_ticket;

    @JoinColumn(name = "id_cliente")
    @ManyToOne
    private Cliente cliente;

    private LocalDate fecha;
    @OneToMany(mappedBy="ticket",
            fetch = FetchType.LAZY,
                orphanRemoval = true)
    private Set<DetalleTicket> detalles=new LinkedHashSet<>();

    @Override
    public String toString() {
        return "Venta{" +
                ", id_ticket=" + id_ticket +
                ", fecha=" + fecha +


                '}';
    }
}
