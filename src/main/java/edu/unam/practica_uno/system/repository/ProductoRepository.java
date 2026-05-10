package edu.unam.practica_uno.system.repository;


import edu.unam.practica_uno.system.model.dto.producto.ProductoBusquedaDTO;
import edu.unam.practica_uno.system.model.dto.producto.ProductoDTO;
import edu.unam.practica_uno.system.model.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto,Long> {
    @Query("SELECT new edu.unam.practica_uno.system.model.dto.producto.ProductoDTO(p.id_producto,p.nombre)" +
            " FROM Producto p WHERE p.nombre LIKE %?1%")
    List<ProductoDTO> findProductoView(String dato);

    @Query("SELECT new edu.unam.practica_uno.system.model.dto.producto.ProductoBusquedaDTO(p.id_producto, p.nombre) " +
            "FROM Producto p WHERE p.nombre LIKE %?1% OR p.sku LIKE %?1%")
    List<ProductoBusquedaDTO> findProductoBusquedaView(String dato);
}
