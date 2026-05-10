package edu.unam.practica_uno.system.service.parte;


import edu.unam.practica_uno.system.exception.NotDataFoundException;
import edu.unam.practica_uno.system.mapping.Mapper;
import edu.unam.practica_uno.system.model.dto.parte.ParteDTO;
import edu.unam.practica_uno.system.model.entity.Parte;
import edu.unam.practica_uno.system.repository.ParteRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ParteServiceImpl implements ParteService {
    private final ParteRepository parteRepository;

    public ParteServiceImpl(ParteRepository parteRepository) {
        this.parteRepository = parteRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ParteDTO> findAll() {
        return parteRepository.findAll().stream()
                .map(Mapper::toParteDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ParteDTO findById(Long id) {
        Parte parte = parteRepository.findById(id)
                .orElseThrow(() -> new NotDataFoundException("No existe la parte con id " + id));
        return Mapper.toParteDTO(parte);
    }

    @Override
    @Transactional
    public ParteDTO save(ParteDTO parteDTO) {
        Parte entity;

        if (parteDTO.getId_parte() != null) {
            // Actualización
            entity = Parte.builder()
                    .id_parte(parteDTO.getId_parte())
                    .sku(parteDTO.getSku())
                    .descripcion(parteDTO.getDescripcion())
                    .ubicacion(parteDTO.getUbicacion())
                    .stock(parteDTO.getStock())
                    .build();
        } else {
            // Alta nueva
            entity = Parte.builder()
                    .sku(parteDTO.getSku())
                    .descripcion(parteDTO.getDescripcion())
                    .ubicacion(parteDTO.getUbicacion())
                    .stock(parteDTO.getStock())
                    .build();
        }

        return Mapper.toParteDTO(parteRepository.save(entity));
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        if (!parteRepository.existsById(id)) {
            throw new NotDataFoundException("No existe la parte con id " + id);
        }
        parteRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ParteDTO> findByPage(Pageable pageable) {
        List<ParteDTO> list = parteRepository.findAll().stream()
                .map(Mapper::toParteDTO)
                .toList();
        int start = Math.min((int) pageable.getOffset(), list.size());
        int end = Math.min((start + pageable.getPageSize()), list.size());
        return new PageImpl<>(list.subList(start, end), pageable, list.size());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ParteDTO> findParteView(String dato) {
        return parteRepository.findParteView(dato);
    }
}
