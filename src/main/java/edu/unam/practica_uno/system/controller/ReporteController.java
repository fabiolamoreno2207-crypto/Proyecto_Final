package edu.unam.practica_uno.system.controller;

import edu.unam.practica_uno.auth.dto.UserInfoDTO;
import edu.unam.practica_uno.auth.service.UserInfoService;
import edu.unam.practica_uno.system.model.dto.cliente.ClienteDTO;
import edu.unam.practica_uno.system.service.cliente.ClienteService;
import edu.unam.practica_uno.system.service.parte.ParteService;
import edu.unam.practica_uno.system.service.producto.ProductoService;
import edu.unam.practica_uno.system.service.ticket.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Controller
@RequestMapping("/reportes")
public class ReporteController {

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private ProductoService productoService;

    @Autowired
    private ParteService parteService;

    @Autowired
    private TicketService ticketService;

    @Value("${ejemplo.imagen.ruta}")
    private String archivoRuta;

    @GetMapping
    public String verReportes() {
        return "reportes";
    }

    @GetMapping("/pdf")
    public String generarReporte(@RequestParam("tipo") String tipo, Model model) {
        model.addAttribute("ruta", archivoRuta);
        model.addAttribute("tipoReporte", tipo); // Para usarlo como título en el HTML

        if ("clientes".equals(tipo)) {
            model.addAttribute("datos", clienteService.findAll());
            return "reportes/reporte-pdf"; // Ruta física: templates/reportes/reporte-pdf.html
        } else if ("productos".equals(tipo)) {
            model.addAttribute("datos", productoService.findAll());
            return "reportes/reporte-pdf";
        } else if ("partes".equals(tipo)) {
            model.addAttribute("datos", parteService.findAll());
            return "reportes/reporte-pdf";
        } else if ("tickets".equals(tipo)) {
            model.addAttribute("datos", ticketService.findAll());
            return "reportes/reporte-pdf";
        }

        return "redirect:/reportes";
    }
}