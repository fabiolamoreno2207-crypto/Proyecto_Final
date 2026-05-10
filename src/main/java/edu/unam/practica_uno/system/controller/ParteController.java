package edu.unam.practica_uno.system.controller;

import edu.unam.practica_uno.system.model.dto.parte.ParteDTO;
import edu.unam.practica_uno.system.service.parte.ParteService;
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
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("partes")
@SessionAttributes("parte")
public class ParteController {
    @ModelAttribute("parte")
    public ParteDTO crearParte() {
        return new ParteDTO();
    }

    @Autowired
    private ParteService parteService;

    @GetMapping("lista-partes")
    public String listaPartes(@RequestParam(name = "page", defaultValue = "0") int page,
                              Model model) {
        Pageable pageable = PageRequest.of(page, 5);
        Page<ParteDTO> parteDTOS = parteService.findByPage(pageable);
        RenderPagina<ParteDTO> renderPagina = new RenderPagina<>("lista-partes", parteDTOS);

        model.addAttribute("partes", parteDTOS);
        model.addAttribute("page", renderPagina);
        model.addAttribute("contenido", "Lista de Partes");

        return "partes/lista-partes";
    }

    @GetMapping("ver-alta-parte")
    public String getAltaParte(Model model) {
        model.addAttribute("contenido", "Nueva Parte");
        return "partes/alta-parte";
    }

    @PostMapping("salvar-parte")
    public String salvarParte(@Valid @ModelAttribute("parte") ParteDTO parteDTO,
                              BindingResult bindingResult,
                              RedirectAttributes redirectAttributes,
                              Model model,
                              SessionStatus sesion) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("contenido", "Verifica los errores siguientes");
            return "partes/alta-parte";
        }

        parteService.save(parteDTO);
        sesion.setComplete();
        redirectAttributes.addFlashAttribute("alerts", "Se modificó con éxito la parte");
        return "redirect:/partes/lista-partes";
    }

    @GetMapping("modificar-parte/{id}")
    public String modificarParte(@PathVariable("id") Long id, Model modelo) {
        ParteDTO parteDTO = parteService.findById(id);
        modelo.addAttribute("parte", parteDTO);
        modelo.addAttribute("contenido", "Modificar Parte");
        return "partes/modificar-parte";
    }

    @GetMapping("eliminar-parte/{id}")
    public String eliminarParte(@PathVariable("id") Long id,
                                RedirectAttributes modelo) {
        parteService.deleteById(id);
        modelo.addFlashAttribute("alerts", "Se borró con éxito la parte");
        return "redirect:/partes/lista-partes";
    }
}
