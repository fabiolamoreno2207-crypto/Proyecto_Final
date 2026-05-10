package edu.unam.practica_uno.system.repository;


import edu.unam.practica_uno.system.model.entity.DetalleTicket;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface DetalleTicketRepository extends JpaRepository<DetalleTicket,Long> {
    @Modifying
    @Transactional
    @Query(value="INSERT INTO detalle_ticket(id_ticket,id_producto,cantidad) "+
          "VALUES(?1,?2,?3)", nativeQuery = true)
    void saveNative(Long id_ticket, Long id_producto, Integer cantidad );
    @Query(value = "SELECT LAST_INSERT_ID()", nativeQuery = true)
    Long getId();
}
