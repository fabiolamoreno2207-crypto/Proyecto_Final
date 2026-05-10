package edu.unam.practica_uno.system.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "producto_parte")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductoParte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_detalle;

    @ManyToOne
    @JoinColumn(name = "id_parte")
    private Parte parte;

    @ManyToOne
    @JoinColumn(name = "id_producto")
    private Producto producto;
    private Integer cantidad;

    @Override
    public String toString() {
        return "ProductoParte{" +
                "id_detalle=" + id_detalle +
                ", cantidad=" + cantidad +
                '}';
    }
}
