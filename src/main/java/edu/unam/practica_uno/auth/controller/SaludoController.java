package edu.unam.practica_uno.auth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/fixit")
public class SaludoController {
    @GetMapping("/bienvenido")
    public String welcome() {

        return "Hello World Spring Security!";
    }
}
