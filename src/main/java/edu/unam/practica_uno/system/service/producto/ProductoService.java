package edu.unam.practica_uno.system.service.producto;


import edu.unam.practica_uno.system.model.dto.producto.ProductoBusquedaDTO;
import edu.unam.practica_uno.system.model.dto.producto.ProductoDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductoService {
    List<ProductoDTO> findAll();
    ProductoDTO findById(Long id_producto);
    ProductoDTO save(ProductoDTO productoDTO);
    void deleteById(Long id);
    Page<ProductoDTO> findByPage(Pageable pageable);

    List<ProductoBusquedaDTO> findP(String dato);
    List<ProductoDTO> findProductoView(String dato);

}


