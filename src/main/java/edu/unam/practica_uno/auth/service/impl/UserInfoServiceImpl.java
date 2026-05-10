package edu.unam.practica_uno.auth.service.impl;

import edu.unam.practica_uno.auth.dto.UserInfoDTO;
import edu.unam.practica_uno.auth.dto.UserInfoRoleDTO;
import edu.unam.practica_uno.auth.exception.UserInfoNotFoundException;
import edu.unam.practica_uno.auth.model.UserInfo;
import edu.unam.practica_uno.auth.model.UserInfoRole;
import edu.unam.practica_uno.auth.repository.UserInfoRepository;
import edu.unam.practica_uno.auth.repository.UserInfoRoleRepository;
import edu.unam.practica_uno.auth.service.UserInfoRoleService;
import edu.unam.practica_uno.auth.service.UserInfoService;
import edu.unam.practica_uno.system.exception.NotDataFoundException;
import edu.unam.practica_uno.system.model.dto.usuario.UsuarioBusquedaDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Service
public class UserInfoServiceImpl implements UserInfoService {

    private final UserInfoRepository userInfoRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserInfoRoleService userInfoRoleService;
    private final UserInfoRoleRepository roleRepository; // NUEVO

    @Autowired
    public UserInfoServiceImpl(UserInfoRepository userInfoRepository,
                               PasswordEncoder passwordEncoder,
                               UserInfoRoleService userInfoRoleService,
                               UserInfoRoleRepository roleRepository) {
        this.userInfoRepository = userInfoRepository;
        this.passwordEncoder = passwordEncoder;
        this.userInfoRoleService = userInfoRoleService;
        this.roleRepository = roleRepository;
    }

    @Override
    public List<UserInfoDTO> findAll() {
        log.info("Service - UserInfoServiceImpl.findAll");
        return userInfoRepository.findAllByOrderByUseIdAsc()
                .stream()
                .map(this::convertEntityToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public UserInfoDTO findById(Long id) throws UserInfoNotFoundException {
        log.info("Service - UserInfoServiceImpl.findById {}", id);
        UserInfo object = userInfoRepository.findById(id)
                .orElseThrow(() -> new UserInfoNotFoundException("No existe el usuario con id " + id));
        return convertEntityToDTO(object);
    }

    @Override
    public UserInfoDTO save(UserInfoDTO userAdmin) throws UserInfoNotFoundException {
        log.info("Service - UserInfoServiceImpl.save object {} ", userAdmin);

        if (existsByUseEmail(userAdmin.getUseEmail())) {
            throw new UserInfoNotFoundException("Ya existe un usuario con email " + userAdmin.getUseEmail());
        }

        // Encriptamos la contraseña antes de guardar
        userAdmin.setUsePasswd(passwordEncoder.encode(userAdmin.getUsePasswd()));

        // Convertimos el DTO a entidad
        UserInfo entity = convertDTOtoEntity(userAdmin);

        // Buscar el rol en BD y asignarlo
        if (userAdmin.getRole() != null && userAdmin.getRole().getUsrId() != null) {
            UserInfoRole rol = roleRepository.findById(userAdmin.getRole().getUsrId())
                    .orElseThrow(() -> new UserInfoNotFoundException("Rol no encontrado"));
            entity.setRole(rol);
        }

        UserInfo saved = userInfoRepository.save(entity);
        return convertEntityToDTO(saved);
    }

    @Override
    public UserInfoDTO findByUseEmail(String email) throws UserInfoNotFoundException {
        UserInfo object = userInfoRepository.findByUseEmail(email);
        if (object == null) {
            throw new UserInfoNotFoundException("No existe el usuario con email " + email);
        }
        return convertEntityToDTO(object);
    }

    @Override
    public Page<UserInfoDTO> findByPage(Pageable pageable) {
        List<UserInfoDTO> list = userInfoRepository.findAll()
                .stream()
                .map(this::convertEntityToDTO)
                .toList();
        int start = Math.min((int) pageable.getOffset(), list.size());
        int end = Math.min((start + pageable.getPageSize()), list.size());
        return new PageImpl<>(list.subList(start, end), pageable, list.size());
    }

    @Override
    public List<UsuarioBusquedaDTO> findUsuarioView(String dato) {
        return userInfoRepository.findUsuarioView(dato);
    }

    @Override
    public void deleteById(Long id) {
        if (!userInfoRepository.existsById(id)) {
            throw new NotDataFoundException("No existe el usuario con id " + id);
        }
        userInfoRepository.deleteById(id);
    }

    @Override
    public Optional<UserInfoDTO> validarUsuario(String user, String clave) {
        return userInfoRepository.findByUseNameAndUsePasswd(user, clave)
                .map(this::convertEntityToDTO);
    }

    private boolean existsByUseEmail(String email) {
        return userInfoRepository.existsByUseEmail(email);
    }

    // Conversión de entidad a DTO
    private UserInfoDTO convertEntityToDTO(UserInfo userInfo) {
        UserInfoDTO dto = new UserInfoDTO();
        dto.setUseId(userInfo.getUseId());
        dto.setUseName(userInfo.getUseName());
        dto.setUseEmail(userInfo.getUseEmail());
        dto.setUsePasswd(userInfo.getUsePasswd());

        if (userInfo.getRole() != null) {
            UserInfoRoleDTO roleDTO = userInfoRoleService.convertEntityToDTO(userInfo.getRole());
            dto.setRole(roleDTO);
        }
        return dto;
    }

    // Conversión de DTO a entidad
    private UserInfo convertDTOtoEntity(UserInfoDTO userInfo) {
        UserInfo entity = new UserInfo();
        entity.setUseId(userInfo.getUseId());
        entity.setUseName(userInfo.getUseName());
        entity.setUseEmail(userInfo.getUseEmail());
        entity.setUsePasswd(userInfo.getUsePasswd());
        // El rol se asigna en save() después de buscarlo en BD
        return entity;
    }
}