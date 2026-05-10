package edu.unam.practica_uno.system.model.entity;


import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "producto")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_producto;
    private String sku;
    private String nombre;
    private String serie;
    private String ubicacion;

    @OneToMany(mappedBy = "producto",
            orphanRemoval = true)
    private List<ProductoParte> detalleParteList;

    @OneToMany(mappedBy = "producto",
            orphanRemoval = true)
    private List<DetalleTicket> detalleVentaList;


    @Override
    public String toString() {
        return "Producto{" +
                "id_producto=" + id_producto +
                ", sku='" + sku + '\'' +
                ", nombre='" + nombre + '\'' +
                ", serie='" + serie + '\'' +
                ", ubicacion='" + ubicacion + '\'' +
                '}';
    }
}
