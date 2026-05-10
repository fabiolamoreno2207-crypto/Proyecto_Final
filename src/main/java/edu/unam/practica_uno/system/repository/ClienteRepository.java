package edu.unam.practica_uno.system.repository;


import edu.unam.practica_uno.system.model.dto.cliente.ClienteBusquedaDTO;
import edu.unam.practica_uno.system.model.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ClienteRepository extends JpaRepository<Cliente,Long> {
    @Query("SELECT new edu.unam.practica_uno.system.model.dto.cliente.ClienteBusquedaDTO(a.id_cliente,a.nombre)" +
            " FROM Cliente a WHERE a.nombre LIKE %?1% or a.email LIKE %?1%")
    List<ClienteBusquedaDTO> findClienteView(String dato);


}
