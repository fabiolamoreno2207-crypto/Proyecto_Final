package edu.unam.practica_uno.auth.service;



import edu.unam.practica_uno.auth.dto.UserInfoRoleDTO;
import edu.unam.practica_uno.auth.exception.UserInfoRoleNotFoundException;
import edu.unam.practica_uno.auth.model.UserInfoRole;

import java.util.List;

public interface UserInfoRoleService {
    List<UserInfoRoleDTO> findAll();
    List<UserInfoRoleDTO> findAllOrderByUsrRoleName();
    UserInfoRoleDTO findById(Long id) throws UserInfoRoleNotFoundException;
    UserInfoRoleDTO save(UserInfoRoleDTO role);
    UserInfoRoleDTO convertEntityToDTO(UserInfoRole userInfo);
    UserInfoRole convertDTOtoEntity(UserInfoRoleDTO userInfo);
}
