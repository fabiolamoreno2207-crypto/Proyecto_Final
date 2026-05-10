package edu.unam.practica_uno.system.model.dto.parte;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ParteDTO {

    private Long id_parte;
    @NotBlank
    private String sku;
    private String descripcion;
    private String ubicacion;
    private Integer stock;

    public ParteDTO(Long id_parte, String descripcion) {
        this.id_parte = id_parte;
        this.descripcion=descripcion;
    }

    @Override
    public String toString() {
        return "ParteDTO{" +
                "id_parte=" + id_parte +
                ", sku='" + sku + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", ubicacion='" + ubicacion + '\'' +
                ", stock=" + stock +
                '}';
    }
}
