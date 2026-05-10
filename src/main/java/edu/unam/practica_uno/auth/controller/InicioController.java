package edu.unam.practica_uno.auth.controller;

import edu.unam.practica_uno.auth.dto.UserInfoDTO;
import edu.unam.practica_uno.auth.dto.UserInfoRoleDTO;
import edu.unam.practica_uno.auth.exception.UserInfoNotFoundException;
import edu.unam.practica_uno.auth.model.UserInfoRole;
import edu.unam.practica_uno.auth.repository.UserInfoRoleRepository;
import edu.unam.practica_uno.auth.service.UserInfoService;
import edu.unam.practica_uno.security.jwt.JWTTokenProvider;
import edu.unam.practica_uno.security.model.UserDetailsImpl;
import edu.unam.practica_uno.security.request.LoginUserRequest;
import edu.unam.practica_uno.security.service.UserDetailsServiceImpl;
import edu.unam.practica_uno.system.service.ReporteService;
import edu.unam.practica_uno.system.service.cliente.ClienteService;
import edu.unam.practica_uno.system.service.parte.ParteService;
import edu.unam.practica_uno.system.service.producto.ProductoService;
import edu.unam.practica_uno.system.service.ticket.TicketService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Cookie;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.HashSet;
import java.util.Set;

@Controller
public class InicioController {
    private final ParteService parteService;
    private final ProductoService productoService;
    private final ClienteService clienteService;
    private final ReporteService reporteService;
    private final TicketService ticketService;
    private final UserInfoService userInfoService;
    private final AuthenticationManager authenticationManager;
    private final JWTTokenProvider jwtTokenProvider;
    private final UserInfoRoleRepository userInfoRoleRepository;
    private final UserDetailsServiceImpl userDetailsService;

    public InicioController(ParteService parteService, ProductoService productoService, ClienteService clienteService,
                            ReporteService reporteService, TicketService ticketService,
                            UserInfoService userInfoService, AuthenticationManager authenticationManager,
                            JWTTokenProvider jwtTokenProvider, UserInfoRoleRepository userInfoRoleRepository,UserDetailsServiceImpl userDetailsService) {
        this.parteService = parteService;
        this.productoService = productoService;
        this.clienteService = clienteService;
        this.reporteService = reporteService;
        this.ticketService = ticketService;
        this.userInfoService = userInfoService;
        this.authenticationManager = authenticationManager;
        this.jwtTokenProvider = jwtTokenProvider;
        this.userInfoRoleRepository = userInfoRoleRepository;
        this.userDetailsService = userDetailsService;
    }

    @GetMapping("/")
    public String home() {
        return "login";
    }

    @GetMapping("/index")
    public String index() {
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // Registro de usuarios
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new UserInfoDTO());
        return "signup_form";
    }

    @PostMapping("/process_register")
    public String processRegister(UserInfoDTO user) throws UserInfoNotFoundException {
        Set<UserInfoRoleDTO> roles = new HashSet<>();
        UserInfoRole role = userInfoRoleRepository.findById(user.getRole().getUsrId())
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));


        user.setRole(UserInfoRoleDTO.builder()
                .usrId(role.getUsrId())
                .usrRoleName(role.getUsrRoleName())
                .build());

        userInfoService.save(user);
        return "register_success";

    }

    // Login con JWT
    @PostMapping("/token")
    public String createAuthenticationToken(@ModelAttribute LoginUserRequest loginUserRequest,
                                            HttpServletResponse res, HttpSession session) throws Exception {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginUserRequest.getUsername(), loginUserRequest.getPassword())
            );
            UserDetailsImpl usuario = (UserDetailsImpl) authentication.getPrincipal();
            String jwtToken = jwtTokenProvider.generateJwtToken(usuario);
            String refreshToken = jwtTokenProvider.generateRefreshToken(usuario);
            Cookie cookie = new Cookie("token", jwtToken);
            addCookie(res, "token", jwtToken, Integer.MAX_VALUE);
            addCookie(res, "refresh_token", refreshToken, (int) (jwtTokenProvider.getRefreshExpiryDuration() / 1000L));
            cookie.setHttpOnly(true);
            cookie.setSecure(true); // si usas HTTPS
            cookie.setAttribute("SameSite", "Strict");
            res.addCookie(cookie);

            session.setAttribute("msg", "Login OK!");
            return "redirect:/index";
        } catch (BadCredentialsException e) {
            session.setAttribute("msg", "Credenciales inválidas");
            return "redirect:/login";
        }
    }

    // Endpoints protegidos por roles
    @GetMapping("/ticket")
    @PreAuthorize("hasRole('CALLCENTER')")
    public String ticket(Model model) {
        model.addAttribute("contenido", "Gestión de Tickets");

        return "ticket";
    }

    @GetMapping("/cliente")
    @PreAuthorize("hasRole('USER')")
    public String cliente(Model model) {
        model.addAttribute("contenido", "Gestión de Clientes");

        return "cliente";
    }

    @GetMapping("/parte")
    @PreAuthorize("hasRole('USER')")
    public String parte(Model model) {
        model.addAttribute("contenido", "Gestión de Partes");

        return "parte";
    }

    @GetMapping("/producto")
    @PreAuthorize("hasRole('USER')")
    public String producto(Model model) {
        model.addAttribute("contenido", "Gestión de Productos");

        return "producto";
    }

    @GetMapping("/reporte")
    @PreAuthorize("hasRole('ADMIN')")
    public String reporte(Model model) {
        model.addAttribute("text", reporteService.getText());
        return "reporte";
    }

    @PostMapping("/refresh")
    public String refreshToken(HttpServletRequest request, HttpServletResponse response, HttpSession session) {
        String refreshToken = getCookieValue(request, "refresh_token");
        if (refreshToken == null || refreshToken.isBlank()) {
            session.setAttribute("msg", "Refresh token missing");
            return "redirect:/login";
        }
        if (!jwtTokenProvider.validateRefreshToken(refreshToken)) {
            session.setAttribute("msg", "Invalid refresh token");
            return "redirect:/login";
        }

        String username = jwtTokenProvider.getIssuer(refreshToken);
        UserDetailsImpl user = (UserDetailsImpl) userDetailsService.loadUserByUsername(username);
        String newAccessToken = jwtTokenProvider.generateJwtToken(user);
        String newRefreshToken = jwtTokenProvider.generateRefreshToken(user);

        addCookie(response, "token", newAccessToken, Integer.MAX_VALUE);
        addCookie(response, "refresh_token", newRefreshToken, (int) (jwtTokenProvider.getRefreshExpiryDuration() / 1000L));
        session.setAttribute("msg", "Token refreshed");
        return "redirect:/index";
    }

    private void addCookie(HttpServletResponse response, String name, String value, int maxAgeSeconds) {
        Cookie cookie = new Cookie(name, value);
        cookie.setMaxAge(maxAgeSeconds);
        //cookie.setSecure(true); // Enable for HTTPS deployments.
        cookie.setHttpOnly(true);
        cookie.setAttribute("SameSite", "Strict");
        response.addCookie(cookie);
    }

    private String getCookieValue(HttpServletRequest request, String name) {
        if (request.getCookies() == null) {
            return null;
        }
        for (Cookie cookie : request.getCookies()) {
            if (name.equals(cookie.getName())) {
                return cookie.getValue();
            }
        }
        return null;
    }
    private Authentication authenticate(String username, String password) throws Exception {
        try {
            return authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(username, password));
        } catch (DisabledException e) {
            throw new Exception("USER_DISABLED", e);
        } catch (BadCredentialsException e) {
            throw new Exception("INVALID_CREDENTIALS", e);
        }
    }

}
