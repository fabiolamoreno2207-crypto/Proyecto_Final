package edu.unam.practica_uno.system.repository;


import edu.unam.practica_uno.system.model.dto.parte.ParteDTO;
import edu.unam.practica_uno.system.model.entity.Parte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ParteRepository extends JpaRepository<Parte,Long> {

    @Query("SELECT new edu.unam.practica_uno.system.model.dto.parte.ParteDTO(p.id_parte, p.descripcion) " +
            "FROM Parte p WHERE p.descripcion LIKE CONCAT('%', ?1, '%')")
    List<ParteDTO> findParteView(String dato);
}
