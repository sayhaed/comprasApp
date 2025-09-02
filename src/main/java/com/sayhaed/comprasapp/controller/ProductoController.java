package com.sayhaed.comprasapp.controller;

import com.sayhaed.comprasapp.dto.ProductoDTO;
import com.sayhaed.comprasapp.dto.ProductoResponseDTO;
import com.sayhaed.comprasapp.entity.Producto;
import com.sayhaed.comprasapp.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/productos")
public class ProductoController {

    private ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public ResponseEntity<List<Producto>> getAllProducts(){
        List<Producto> productos = productoService.getAllProducts();
        return ResponseEntity.ok(productos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Producto> getProductoById(@PathVariable int id){
        Producto producto = productoService.getProductoById(id);
        return ResponseEntity.ok(producto);
    }

    @PostMapping
    public ResponseEntity<ProductoResponseDTO> registerProducto(@Valid @RequestBody ProductoDTO productoDTO){
        Producto producto = productoService.registerProducto(productoDTO);
        ProductoResponseDTO productoResp = new ProductoResponseDTO();
        productoResp.setId(producto.getId());
        productoResp.setNombre(producto.getNombre());
        productoResp.setDescripcion(producto.getDescripcion());
        return new ResponseEntity<>(productoResp, HttpStatus.CREATED);
    }

    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<Producto> getProductoByNombre(@PathVariable String nombre){
        Producto producto = productoService.getProductoByNombre(nombre);
        return ResponseEntity.ok(producto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponseDTO> updateProducto(@PathVariable int id, @Valid @RequestBody ProductoDTO productoDTO){
        Producto productoUpdated = productoService.updateProducto(id,productoDTO);
        ProductoResponseDTO productoResponseDTO = new ProductoResponseDTO();
        productoResponseDTO.setId(productoUpdated.getId());
        productoResponseDTO.setNombre(productoUpdated.getNombre());
        productoResponseDTO.setDescripcion(productoUpdated.getDescripcion());
        return ResponseEntity.ok(productoResponseDTO);
    }

    @GetMapping("/nombrea/{nombre}")
    public ResponseEntity<List<Producto>> getAllProductosByNombre(@PathVariable String nombre){
        List<Producto> productos = productoService.getAllProductsByName(nombre);
        return ResponseEntity.ok(productos);
    }

    @GetMapping("/filtrar")
    public ResponseEntity<List<Producto>> getProductosByNombreAndDescripcion(@RequestParam String nombre,@RequestParam String descripcion){
        List<Producto> productos = productoService.getAllProductsByNombreAndDescripcion(nombre,descripcion);
        return ResponseEntity.ok(productos);
    }

}
