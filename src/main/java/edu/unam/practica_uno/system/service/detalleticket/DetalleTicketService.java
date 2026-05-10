package edu.unam.practica_uno.system.service.detalleticket;

public interface DetalleTicketService {
   // DetalleVentaDTO save(DetalleVentaDTO detalleVentaDTO);
    void saveNative(Long id_ticket, Long id_producto, Integer cantidad );
    Long getId();
}
