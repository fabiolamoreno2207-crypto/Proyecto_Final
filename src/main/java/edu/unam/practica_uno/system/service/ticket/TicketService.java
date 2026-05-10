package edu.unam.practica_uno.system.service.ticket;


import edu.unam.practica_uno.system.model.dto.ticket.FormularioItemsDTO;
import edu.unam.practica_uno.system.model.dto.ticket.TicketDTO;
import edu.unam.practica_uno.system.model.dto.ticket.TicketDetalleTicketDTO;
import edu.unam.practica_uno.system.model.entity.Ticket;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;

public interface TicketService {
    List<TicketDTO> findAll();
    TicketDTO findById(Long id);
    Ticket findByIdReturnEntity(Long id);
    TicketDTO save(TicketDTO ticketDTO);
    void deleteById(Long id);
    void registerTicket(FormularioItemsDTO formulario);
    Page<TicketDetalleTicketDTO> findDateTicket(LocalDate fechaUno, LocalDate  fechaDos, Pageable pageable);
}
