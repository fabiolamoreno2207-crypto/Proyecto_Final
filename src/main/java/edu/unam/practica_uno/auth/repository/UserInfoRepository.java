package edu.unam.practica_uno.auth.repository;


import edu.unam.practica_uno.auth.model.UserInfo;
import edu.unam.practica_uno.system.model.dto.usuario.UsuarioBusquedaDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserInfoRepository extends JpaRepository<UserInfo, Long> {
    List<UserInfo> findAllByOrderByUseIdAsc();
    UserInfo findByUseEmail(String email);
    boolean existsByUseEmail(String email);
    Optional<UserInfo> findByUseNameAndUsePasswd(String useName, String usePasswd);

    @Query("SELECT new edu.unam.practica_uno.system.model.dto.usuario.UsuarioBusquedaDTO(u.useId, u.useName) " +
            "FROM UserInfo u " +
            "WHERE u.useName LIKE CONCAT('%', ?1, '%') OR u.useEmail LIKE CONCAT('%', ?1, '%')")
    List<UsuarioBusquedaDTO> findUsuarioView(String dato);
}
