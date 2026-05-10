package edu.unam.practica_uno.system.service.cliente;


import edu.unam.practica_uno.system.model.dto.cliente.ClienteBusquedaDTO;
import edu.unam.practica_uno.system.model.dto.cliente.ClienteDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ClienteService {
    List<ClienteDTO> findAll();
    ClienteDTO findById(Long id);
    ClienteDTO save(ClienteDTO clienteDTO);
    void deleteById(Long id);
    Page<ClienteDTO> findByPage(Pageable pageable);
    List<ClienteBusquedaDTO> findClienteView(String dato);

}
