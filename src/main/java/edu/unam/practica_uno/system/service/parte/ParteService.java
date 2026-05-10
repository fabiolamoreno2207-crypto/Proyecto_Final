package edu.unam.practica_uno.system.service.parte;

import edu.unam.practica_uno.system.model.dto.parte.ParteDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ParteService {
    List<ParteDTO> findAll();
    ParteDTO findById(Long id);
    ParteDTO save(ParteDTO parteDTO);
    void deleteById(Long id);
    Page<ParteDTO> findByPage(Pageable pageable);
    List<ParteDTO> findParteView(String dato);
}
