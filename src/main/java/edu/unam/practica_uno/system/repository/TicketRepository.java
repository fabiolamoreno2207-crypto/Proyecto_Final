package edu.unam.practica_uno.system.repository;


import edu.unam.practica_uno.system.model.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket,Long> {
    @Query(value="SELECT a FROM Ticket a WHERE a.fecha BETWEEN ?1 AND ?2 ORDER BY a.fecha ASC")
    List<Ticket> findDateTicket(LocalDate fechaUno, LocalDate  fechaDos);
}
