package edu.unam.practica_uno.system.service.detalleticket;


import edu.unam.practica_uno.system.repository.DetalleTicketRepository;
import org.springframework.stereotype.Service;

@Service
public class DetalleTicketServiceImpl implements DetalleTicketService {
    private final DetalleTicketRepository detalleTicketRepository;


    public DetalleTicketServiceImpl(DetalleTicketRepository detalleTicketRepository) {
        this.detalleTicketRepository = detalleTicketRepository;

    }



    @Override
    public void saveNative(Long id_ticket, Long id_producto, Integer cantidad) {
        detalleTicketRepository.saveNative(id_ticket,id_producto,cantidad);

    }

    @Override
    public Long getId() {
        return detalleTicketRepository.getId();
    }
}
