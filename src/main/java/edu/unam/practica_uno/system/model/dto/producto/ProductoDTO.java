package edu.unam.practica_uno.system.model.dto.producto;

import edu.unam.practica_uno.system.model.dto.productoparte.ProductoParteDTO;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductoDTO {
    private Long id_producto;
    @NotBlank
    private String sku;
    private String nombre;
    private String serie;
    private String ubicacion;

    private List<ProductoParteDTO> partes = new ArrayList<>();
    public ProductoDTO(Long id_producto, String nombre) {
        this.id_producto = id_producto;
        this.nombre=nombre;
    }

    @Override
    public String toString() {
        return "ProductoDTO{" +
                "id_producto=" + id_producto +
                ", sku='" + sku + '\'' +
                ", nombre='" + nombre + '\'' +
                ", serie='" + serie + '\'' +
                ", ubicacion='" + ubicacion + '\'' +
                '}';
    }
}
