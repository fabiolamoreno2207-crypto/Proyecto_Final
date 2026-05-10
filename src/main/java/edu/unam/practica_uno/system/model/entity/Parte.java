package edu.unam.practica_uno.system.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "parte")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Parte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_parte;
    private String sku;
    private String descripcion;
    private String ubicacion;
    private Integer stock;


    @OneToMany(mappedBy="parte",
            fetch = FetchType.LAZY,
            orphanRemoval = true)
    private Set<ProductoParte> detalles=new LinkedHashSet<>();

    @Override
    public String toString() {
        return "Parte{" +
                "id_parte=" + id_parte +
                ", sku='" + sku + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", ubicacion='" + ubicacion + '\'' +
                ", stock=" + stock +
                '}';
    }
}

