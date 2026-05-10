package edu.unam.practica_uno.system.controller;


import edu.unam.practica_uno.auth.dto.UserInfoDTO;
import edu.unam.practica_uno.auth.exception.UserInfoNotFoundException;
import edu.unam.practica_uno.auth.service.UserInfoService;
import edu.unam.practica_uno.system.model.dto.usuario.UsuarioBusquedaDTO;
import edu.unam.practica_uno.system.util.RenderPagina;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("usuarios")
public class UsuarioController {

    @Value("${ejemplo.imagen.ruta}")
    private String archivoRuta;

    @ModelAttribute("usuario")
    public UserInfoDTO crearUsuario() {
        return new UserInfoDTO();
    }

    @Autowired
    private UserInfoService usuarioService;

    @GetMapping("lista-usuarios")
    public String listaUsuarios(@RequestParam(name = "page", defaultValue = "0") int page,
                                Model model) {
        Pageable pageable = PageRequest.of(page, 5);
        Page<UserInfoDTO> usuarioDTO = usuarioService.findByPage(pageable);
        RenderPagina<UserInfoDTO> renderPagina = new RenderPagina<>("usuarios/lista-usuario", usuarioDTO);

        model.addAttribute("usuarios", usuarioDTO);
        model.addAttribute("page", renderPagina);
        model.addAttribute("contenido", "Lista de Usuarios");

        return "usuarios/lista-usuario";
    }

    @GetMapping("usuarios-pdf")
    public String generarPdf(Model model) {
        List<UserInfoDTO> usuarioDTO = usuarioService.findAll();
        model.addAttribute("datos", usuarioDTO);
        model.addAttribute("ruta", archivoRuta);
        return "usuarios/usuarios-pdf";
    }

    @GetMapping("buscar-usuarios-lista")
    public String buscarAutocompletar(Model model) {
        model.addAttribute("usuario", new UserInfoDTO());
        model.addAttribute("contenido", "Buscar Usuarios por Nombre");
        return "usuarios/modificar-usuario";
    }

    @GetMapping("eliminar-usuarios-lista")
    public String eliminarAutocompletar(Model model) {
        model.addAttribute("usuario", new UserInfoDTO());
        model.addAttribute("contenido", "Buscar Usuarios por Nombre para eliminar");
        return "usuarios/eliminar-usuario";
    }

    @GetMapping("ver-alta-usuario")
    public String verAlta(Model model) {
        model.addAttribute("datos", new UserInfoDTO());
        model.addAttribute("contenido", "Alta Usuario");
        return "usuarios/alta_usuario";
    }

    @GetMapping(value = "buscar-usuario-nombre/{dato}", produces = "application/json")
    public @ResponseBody List<UsuarioBusquedaDTO> buscarEspecie(@PathVariable String dato) {
        return usuarioService.findUsuarioView(dato);
    }

    @PostMapping("buscar-usuario-tabla")
    public String buscarUsuarioTabla(@ModelAttribute("usuario") UserInfoDTO usuario,
                                     Model model) {
        if (usuario.getUseId() == null) {
            model.addAttribute("contenido", "Debe seleccionar un usuario válido");
            return "usuarios/modificar-usuario";
        }
        try {
            UserInfoDTO datos = usuarioService.findById(usuario.getUseId());
            model.addAttribute("contenido", "Buscar Usuarios por Nombre/Correo");
            model.addAttribute("usuario", new UserInfoDTO());
            model.addAttribute("datos", datos);
        } catch (UserInfoNotFoundException e) {
            model.addAttribute("alerts", "Usuario no encontrado");
        }
        return "usuarios/modificar-usuario";
    }

    @PostMapping("buscar-usuario-tabla-eliminar")
    public String buscarTablaEliminar(@Valid @ModelAttribute("usuario") UserInfoDTO usuario,
                                      BindingResult result, Model model) {
        try {
            UserInfoDTO cl = usuarioService.findById(usuario.getUseId());
            model.addAttribute("contenido", "Eliminar Usuario");
            model.addAttribute("usuario", new UserInfoDTO());
            model.addAttribute("datos", cl);
        } catch (UserInfoNotFoundException e) {
            model.addAttribute("alerts", "Usuario no encontrado");
        }
        return "usuarios/eliminar-usuario";
    }

    @PostMapping("salvar-usuario")
    public String guardarUsuario(@ModelAttribute("datos") UserInfoDTO usuario,
                                 RedirectAttributes flash) {
        try {
            usuarioService.save(usuario);
            if (usuario.getUseId() != null) {
                flash.addFlashAttribute("alerts", "Se modificó con éxito");
                return "redirect:/usuarios/buscar-usuarios-lista";
            } else {
                flash.addFlashAttribute("alerts", "Se almacenó con éxito");
                return "redirect:/usuarios/ver-alta-usuario";
            }
        } catch (UserInfoNotFoundException e) {
            flash.addFlashAttribute("alerts", "Error al guardar usuario: " + e.getMessage());
            return "redirect:/usuarios/ver-alta-usuario";
        }
    }

    @PostMapping("eliminar-usuario")
    public String eliminarUsuario(@ModelAttribute("datos") UserInfoDTO usuarioDTO,
                                  Model model) {
        usuarioService.deleteById(usuarioDTO.getUseId());
        model.addAttribute("contenido", "Buscar Usuarios por Nombre/Correo para eliminar");
        model.addAttribute("alerts", "Se eliminó con éxito");
        model.addAttribute("datos", null);
        return "usuarios/eliminar-usuario";
    }
}