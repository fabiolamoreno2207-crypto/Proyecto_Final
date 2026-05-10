package edu.unam.practica_uno.system.service.productoparte;


import edu.unam.practica_uno.system.repository.ProductoParteRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductoParteServiceImpl implements ProductoParteService{
    private final ProductoParteRepository productoParteRepository;

    public ProductoParteServiceImpl(ProductoParteRepository productoParteRepository) {
        this.productoParteRepository = productoParteRepository;
    }
    @Override
    public void saveNative(Long id_producto, Long id_parte, Integer cantidad) {
        productoParteRepository.saveNative(id_producto, id_parte, cantidad);
    }

    @Override
    public Long getId() {
        return productoParteRepository.getId();
    }




}
