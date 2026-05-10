package edu.unam.practica_uno.system.repository;


import edu.unam.practica_uno.system.model.entity.ProductoParte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

public interface ProductoParteRepository extends JpaRepository<ProductoParte, Long> {
    @Modifying
    @Transactional
    @Query(value = "INSERT INTO producto_parte(id_producto, id_parte, cantidad) " +
            "VALUES(?1, ?2, ?3)", nativeQuery = true)
    void saveNative(Long id_producto, Long id_parte, Integer cantidad);

    @Query(value = "SELECT LAST_INSERT_ID()", nativeQuery = true)
    Long getId();


}
