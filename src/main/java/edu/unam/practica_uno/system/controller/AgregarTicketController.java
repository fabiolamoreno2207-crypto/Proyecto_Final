package edu.unam.practica_uno.system.controller;


import edu.unam.practica_uno.system.model.dto.cliente.ClienteDTO;
import edu.unam.practica_uno.system.model.dto.producto.ProductoDTO;
import edu.unam.practica_uno.system.model.dto.ticket.FormularioItemsDTO;
import edu.unam.practica_uno.system.model.dto.ticket.TicketBusquedaFechaDTO;
import edu.unam.practica_uno.system.model.dto.ticket.TicketDetalleTicketDTO;
import edu.unam.practica_uno.system.service.cliente.ClienteService;
import edu.unam.practica_uno.system.service.producto.ProductoService;
import edu.unam.practica_uno.system.service.ticket.TicketService;
import edu.unam.practica_uno.system.util.RenderPagina;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

@Controller
@RequestMapping("agregar-ticket")
@SessionAttributes({"ticket","fecha-ticket"})
public class AgregarTicketController {

    @Autowired
    ClienteService clienteService;

    @Autowired
    ProductoService productoService;

    @Autowired
    TicketService ticketService;

    @GetMapping("ver-agregar-ticket")
    public String agregarTicket(Model model) {
        FormularioItemsDTO ticket = new FormularioItemsDTO();
        ticket.setProductoDTO(new ProductoDTO());
        model.addAttribute("contenido", "Registrar Tickets");
        model.addAttribute("ticket", ticket);
        return "tickets/registro-tickets";
    }

    @PostMapping("buscar-cliente-tabla-registro")
    public String buscarTabla(@ModelAttribute("ticket") FormularioItemsDTO formulario
            , BindingResult result, Model model, RedirectAttributes flash) {
        ClienteDTO cl = clienteService.findById(formulario.getId_cliente());
        model.addAttribute("contenido", "Registrar Tickets");
        //model.addAttribute("cliente",new ClienteDTO());
        model.addAttribute("datos", cl);
        model.addAttribute("producto", new ProductoDTO());
        return "tickets/registro-tickets";
    }

    @GetMapping(value = "buscar-producto-nombre/{dato}", produces = "application/json")
    public @ResponseBody List<ProductoDTO> buscarEspecie(@PathVariable String dato) {
        return productoService.findProductoView(dato);
    }
    @PostMapping("buscar-producto-tabla-registro")
    public String buscarTablaProducto(@Valid @ModelAttribute("ticket") FormularioItemsDTO formulario,
                                      BindingResult result, Model model, RedirectAttributes flash) {
        ProductoDTO producto = productoService.findById(formulario.getProductoDTO().getId_producto());

        // limpiar campo de búsqueda
        formulario.setProductoDTO(new ProductoDTO()); // 👈 reinicializar para el siguiente input

        // agregar producto a la lista
        formulario.getListaCompra().add(producto);

        model.addAttribute("contenido", "Registrar Tickets");
        model.addAttribute("datos", "datos");
        return "tickets/registro-tickets";
    }

    @GetMapping("eliminar-producto/{id}")
    public String eliminarLote(@PathVariable("id") Long id,
                               Model model) {
        FormularioItemsDTO elemento = (FormularioItemsDTO) model.getAttribute("ticket");
        Iterator<ProductoDTO> iter = elemento.getListaCompra().iterator();
        while (iter.hasNext()) {
            ProductoDTO ob = iter.next();
            if (Objects.equals(id, ob.getId_producto())) {
                iter.remove(); // solo eliminamos el producto
                break;
            }
        }

        model.addAttribute("contenido", "Registrar Tickets");
        model.addAttribute("datos", "datos");
        return "tickets/registro-tickets";
    }
    @GetMapping("cerrar-ticket")
    public String cerrarTicket(Model model,RedirectAttributes flash){
        FormularioItemsDTO elemento = (FormularioItemsDTO) model.getAttribute("ticket");
        ticketService.registerTicket(elemento);
        flash.addFlashAttribute("alerts","Se almaceno el ticket");
        return "redirect:/agregar-ticket/ver-agregar-ticket";
    }

    @GetMapping("ver-detalle-ticket")
    public String verDetalleTicket(Model model){
        model.addAttribute("contenido","Detalle de ticket");
        return "tickets/ver-tickets-detalle";
    }
    @PostMapping("recibir-fechas")
    public String recibirFechas(@RequestParam(value="fechauno") String fechaUno,
                                @RequestParam(value="fechados") String fechaDos,
                                Model modelo){

        TicketBusquedaFechaDTO ticketBusquedaFechaDTO=TicketBusquedaFechaDTO.builder()
                .fechaUno(LocalDate.parse(fechaUno))
                .fechaDos(LocalDate.parse(fechaDos))
                .build();
        System.out.println(ticketBusquedaFechaDTO.getFechaUno());
        modelo.addAttribute("fecha-ticket",ticketBusquedaFechaDTO);
        modelo.addAttribute("contenido","Lista de Detalle Tickets");
        return "redirect:/agregar-ticket/lista-ticket-busqueda";
    }

    @GetMapping("lista-ticket-busqueda")
    public String verListaTickets(@RequestParam(name="page", defaultValue = "0") int page,
                                  Model modelo) {
        TicketBusquedaFechaDTO fechas = (TicketBusquedaFechaDTO) modelo.getAttribute("fecha-ticket");
        if (fechas == null) {
            modelo.addAttribute("alerts", "Primero selecciona un rango de fechas");
            return "tickets/ver-tickets-detalle"; // o redirigir a formulario
        }

        Pageable pageable = PageRequest.of(page, 5);
        Page<TicketDetalleTicketDTO> listaDatos = ticketService.findDateTicket(fechas.getFechaUno(), fechas.getFechaDos(), pageable);

        RenderPagina<TicketDetalleTicketDTO> renderPagina = new RenderPagina<>("lista-ticket-busqueda", listaDatos);
        modelo.addAttribute("fechauno", fechas.getFechaUno());
        modelo.addAttribute("fechados", fechas.getFechaDos());
        modelo.addAttribute("lista", listaDatos);
        modelo.addAttribute("page", renderPagina);
        return "tickets/ver-tickets-detalle";
    }

}
