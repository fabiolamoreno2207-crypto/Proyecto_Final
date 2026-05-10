package edu.unam.practica_uno.system.service.producto;


import edu.unam.practica_uno.system.exception.NotDataFoundException;
import edu.unam.practica_uno.system.mapping.Mapper;
import edu.unam.practica_uno.system.model.dto.producto.ProductoBusquedaDTO;
import edu.unam.practica_uno.system.model.dto.producto.ProductoDTO;
import edu.unam.practica_uno.system.model.entity.Producto;
import edu.unam.practica_uno.system.repository.ProductoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductoServicioImpl implements ProductoService {


    private final ProductoRepository productoRepository;

    public ProductoServicioImpl(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;

    }



    @Override
    @Transactional(readOnly = true)
    public List<ProductoDTO> findAll() {
        return productoRepository.findAll().stream().map(Mapper::toProductoDTO).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ProductoDTO findById(Long id) {
        Producto producto=productoRepository.findById(id)
                .orElseThrow(()->new NotDataFoundException("No existe el dato"));
        return Mapper.toProductoDTO(producto);
    }

    @Override
    @Transactional
    public ProductoDTO save(ProductoDTO productoDTO) {
        Producto proc;

        if (productoDTO.getId_producto() != null) {
            // Actualización de producto existente
            proc = Producto.builder()
                    .id_producto(productoDTO.getId_producto())
                    .sku(productoDTO.getSku())
                    .nombre(productoDTO.getNombre())
                    .serie(productoDTO.getSerie())
                    .ubicacion(productoDTO.getUbicacion())
                    .build();
        } else {
            // Alta de producto nuevo
            proc = Producto.builder()
                    .sku(productoDTO.getSku())
                    .nombre(productoDTO.getNombre())
                    .serie(productoDTO.getSerie())
                    .ubicacion(productoDTO.getUbicacion())
                    .build();
        }

        return Mapper.toProductoDTO(productoRepository.save(proc));
    }
    @Override
    @Transactional
    public void deleteById(Long id) {
        if(!productoRepository.existsById(id)){
            throw new NotDataFoundException("No existe el dato");
        }
        productoRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductoDTO> findByPage(Pageable pageable) {
        List<ProductoDTO> list=productoRepository.findAll().stream()
                .map(Mapper::toProductoDTO).toList();
        int start = Math.min((int)pageable.getOffset(), list.size());
        int end = Math.min((start + pageable.getPageSize()), list.size());
        return new PageImpl<>(list.subList(start,end),pageable, list.size());
    }

    @Override
    public List<ProductoBusquedaDTO> findP(String dato) {
        return productoRepository.findProductoBusquedaView(dato);
    }

    @Override
    public List<ProductoDTO> findProductoView(String dato) {
        return productoRepository.findProductoView(dato);
    }


}
