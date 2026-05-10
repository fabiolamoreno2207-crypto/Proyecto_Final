package edu.unam.practica_uno.auth.service;


import edu.unam.practica_uno.auth.dto.UserInfoDTO;
import edu.unam.practica_uno.auth.exception.UserInfoNotFoundException;
import edu.unam.practica_uno.system.model.dto.usuario.UsuarioBusquedaDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface UserInfoService {
    List<UserInfoDTO> findAll();
    UserInfoDTO findById(Long id) throws UserInfoNotFoundException;
    UserInfoDTO save(UserInfoDTO userAdmin) throws UserInfoNotFoundException;
    UserInfoDTO findByUseEmail(String email) throws UserInfoNotFoundException;
    Page<UserInfoDTO> findByPage(Pageable pageable);
    List<UsuarioBusquedaDTO> findUsuarioView(String dato);
    void deleteById(Long id);
    Optional<UserInfoDTO> validarUsuario(String user, String clave);
}
