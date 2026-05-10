package edu.unam.practica_uno.system.service.productoparte;

public interface ProductoParteService {
    void saveNative(Long id_producto, Long id_parte, Integer cantidad);
    Long getId();

}
