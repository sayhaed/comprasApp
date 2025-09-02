package com.sayhaed.comprasapp.service;

import com.sayhaed.comprasapp.dto.ProductoDTO;
import com.sayhaed.comprasapp.entity.Producto;

import java.util.List;

public interface ProductoService {
    Producto registerProducto(ProductoDTO productoDTO);
    List<Producto> getAllProducts();
    Producto getProductoById(int id);
    Producto getProductoByNombre(String nombre);
    Producto updateProducto(int id,ProductoDTO productoDTO);
    List<Producto> getAllProductsByName(String nombre);
    List<Producto> getAllProductsByNombreAndDescripcion(String nombre, String descripcion);

}
