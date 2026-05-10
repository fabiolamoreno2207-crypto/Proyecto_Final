package edu.unam.practica_uno.system.model.dto.producto;



import edu.unam.practica_uno.system.model.dto.productoparte.ProductoParteDTO;

import java.util.List;

public class ProductoDetalleParteDTO {
    private String fecha;
    private String total;
    private List<ProductoParteDTO> detalle;
    private String cliente;
}
