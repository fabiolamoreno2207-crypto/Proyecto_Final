package edu.unam.practica_uno.system.service.ticket;


import edu.unam.practica_uno.system.exception.NotDataFoundException;
import edu.unam.practica_uno.system.mapping.Mapper;
import edu.unam.practica_uno.system.model.dto.detalleticket.DetalleTicketDTO;
import edu.unam.practica_uno.system.model.dto.ticket.FormularioItemsDTO;
import edu.unam.practica_uno.system.model.dto.ticket.TicketDTO;
import edu.unam.practica_uno.system.model.dto.ticket.TicketDetalleTicketDTO;
import edu.unam.practica_uno.system.model.entity.Cliente;
import edu.unam.practica_uno.system.model.entity.DetalleTicket;
import edu.unam.practica_uno.system.model.entity.Ticket;
import edu.unam.practica_uno.system.repository.TicketRepository;
import edu.unam.practica_uno.system.service.cliente.ClienteService;
import edu.unam.practica_uno.system.service.detalleticket.DetalleTicketService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class TicketServiceImpl implements TicketService {
    private final TicketRepository ticketRepository;
    private final ClienteService clienteService;
    private final DetalleTicketService detalleTicketService;


    public TicketServiceImpl(TicketRepository ticketRepository, ClienteService clienteService, DetalleTicketService detalleTicketService) {
        this.ticketRepository = ticketRepository;
        this.clienteService = clienteService;
        this.detalleTicketService = detalleTicketService;
    }

    @Override
    public List<TicketDTO> findAll() {
        return ticketRepository.findAll().stream().map(Mapper::toTicketDTO).toList();
    }

    @Override
    public TicketDTO findById(Long id) {
        Ticket ticket=ticketRepository.findById(id)
                .orElseThrow(()->new NotDataFoundException("No existe el dato"));
        return Mapper.toTicketDTO(ticket);
    }

    @Override
    public Ticket findByIdReturnEntity(Long id) {
        return ticketRepository.findById(id).orElseThrow(()->new NotDataFoundException("No existe el dato"));
    }

    @Override
    public TicketDTO save(TicketDTO ticketDTO) {
        //buscar entity cliente
        Cliente cliente=Mapper.toCliente(
                clienteService.findById(ticketDTO.getCliente()));

        Ticket vent=null;
        if(ticketDTO.getId_ticket()==null){
            vent= Ticket.builder()
                    .id_ticket(ticketDTO.getId_ticket())
                    .cliente(cliente)
                    .fecha(ticketDTO.getFecha())
                    .build();
        }
        if(vent!=null){
            ticketRepository.save(vent);
        }
        return Mapper.toTicketDTO(vent);
    }

    @Override
    public void deleteById(Long id) {

    }

    @Override
    public void registerTicket(FormularioItemsDTO formulario) {
        TicketDTO ticketDTO =new TicketDTO();
        LocalDate ahora = LocalDate.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        ticketDTO = TicketDTO.builder()
                .cliente(formulario.getId_cliente())
                .fecha(ahora)
                .build();
        TicketDTO ticketDTOFinal =this.save(ticketDTO);
        //buscar la cantidad
        do{
            Long id_producto=formulario.getListaCompra().get(0).getId_producto();
            int cantidad= Math.toIntExact(formulario.getListaCompra().stream()
                    .filter(productoDTO -> Objects.equals(productoDTO.getId_producto(), id_producto))
                    .count());
            detalleTicketService.saveNative(
                    ticketDTOFinal.getId_ticket(),
                    id_producto,
                    cantidad);
            formulario.getListaCompra().removeIf(p-> Objects.equals(p.getId_producto(), id_producto));
        }while (!formulario.getListaCompra().isEmpty());





    }



    @Override
    public Page<TicketDetalleTicketDTO> findDateTicket(LocalDate fechaUno, LocalDate fechaDos, Pageable pageable) {
        List<Ticket> datos=ticketRepository.findDateTicket(fechaUno,fechaDos);
        List<TicketDetalleTicketDTO> lista=new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        for (Ticket elemento:datos){
            TicketDetalleTicketDTO detalle= TicketDetalleTicketDTO.builder()
                    .fecha(elemento.getFecha().format(formatter))
                    .cliente(elemento.getCliente().getNombre())
                    .detalle(new ArrayList<>())
                    .build();
            for(DetalleTicket d:elemento.getDetalles()){
                DetalleTicketDTO v= DetalleTicketDTO.builder()
                        .cantidad(d.getCantidad().toString())
                        .productoNombre(d.getProducto().getNombre())
                        .build();
                detalle.getDetalle().add(v);
            }
            lista.add(detalle);
        }
        int start = Math.min((int)pageable.getOffset(), lista.size());
        int end = Math.min((start + pageable.getPageSize()), lista.size());
        Page<TicketDetalleTicketDTO> page=new PageImpl<>(lista.subList(start,end),pageable,lista.size());
        return page;
    }
}
