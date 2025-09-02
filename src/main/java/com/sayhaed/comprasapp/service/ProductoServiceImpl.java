package com.sayhaed.comprasapp.service;

import com.sayhaed.comprasapp.dto.ProductoDTO;
import com.sayhaed.comprasapp.entity.Producto;
import com.sayhaed.comprasapp.exception.ProductoIdNoEncontrado;
import com.sayhaed.comprasapp.exception.ProductoYaExisteException;
import com.sayhaed.comprasapp.repository.ProductoRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@Slf4j
@Service
public class ProductoServiceImpl implements ProductoService{

    @Autowired
    private ProductoRepository productoRepository;

    //registrar el producto
    @Override
    public Producto registerProducto(ProductoDTO productoDTO){

        if(productoRepository.existsByNombreAndDescripcion(productoDTO.getNombre(), productoDTO.getDescripcion())){
            log.warn("Intento de duplicado en update");
            throw new ProductoYaExisteException("Producto ya existe con esa descripción.");
        }

        Producto producto = new Producto();
        producto.setNombre(productoDTO.getNombre());
        producto.setPrecio(productoDTO.getPrecio());
        producto.setDescripcion(productoDTO.getDescripcion());
        log.info("Producto registrado");
        return productoRepository.save(producto);
    }

    //traer todos los productos
    @Override
    public List<Producto> getAllProducts() {
        return productoRepository.findAll();
    }

    //traer producto por id
    @Override
    public Producto getProductoById(int id) {
        return productoRepository.findById(id)
                .orElseThrow(()-> new ProductoIdNoEncontrado("Id no encontrado: "+id));
    }

    @Override
    public Producto getProductoByNombre(String nombre) {
        return productoRepository.findByNombre(nombre)
                .orElseThrow(()-> new ProductoIdNoEncontrado("Producto con Nombre " + nombre + " no encontrado: "));
    }

    @Override
    public List<Producto> getAllProductsByName(String nombre){
        List<Producto> productos = productoRepository.findAllByNombre(nombre);
        if (productos.isEmpty()) {
            throw new ProductoIdNoEncontrado("Producto con Nombre " + nombre + " no encontrado.");
        }
        return productos;
    }

    @Override
    public Producto updateProducto(int id, ProductoDTO productoDTO) {
        Producto producto = getProductoById(id);

        boolean duplicado = productoRepository.existsByNombreAndDescripcion(productoDTO.getNombre(), productoDTO.getDescripcion()) &&
                (!producto.getNombre().equals(productoDTO.getNombre()) || !producto.getDescripcion().equals(productoDTO.getDescripcion()));

        if (duplicado) {
            log.warn("Intento de duplicado en update");
            throw new ProductoYaExisteException("Ya existe un producto con ese nombre y descripción.");
        }

        producto.setDescripcion(productoDTO.getDescripcion());
        producto.setPrecio(productoDTO.getPrecio());
        producto.setNombre(productoDTO.getNombre());

        return productoRepository.save(producto);
    }

    @Override
    public List<Producto> getAllProductsByNombreAndDescripcion(String nombre, String descripcion){
        List<Producto> productos = productoRepository.findAllByNombreAndDescripcion(nombre,descripcion);
        if (productos.isEmpty()){
            throw new ProductoIdNoEncontrado("No se encontraron productos con nombre: "+nombre+" y " + descripcion +". ");
        }
        return productos;
    }
}
