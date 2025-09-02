package com.sayhaed.comprasapp.controller;

import com.sayhaed.comprasapp.dto.CompraProductoDTO;
import com.sayhaed.comprasapp.entity.CompraProducto;
import com.sayhaed.comprasapp.service.CompraProductoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/CompraProducto")
public class CompraProductoController {

    public CompraProductoService compraProductoService;

    public CompraProductoController(CompraProductoService compraProductoService){
        this.compraProductoService=compraProductoService;
    }

    @GetMapping
    public ResponseEntity<List<CompraProducto>> getAllCompraProducto(){
        List<CompraProducto> compraProducto = compraProductoService.getAllCompras();
        return ResponseEntity.ok(compraProducto);
    }

    @PostMapping
    public ResponseEntity<CompraProductoDTO> registerCompraProducto(@Valid @RequestBody CompraProductoDTO compraProductoDTO){
        CompraProducto compraProducto = compraProductoService.registerCompraProducto(compraProductoDTO);
        return new ResponseEntity<>(compraProductoDTO, HttpStatus.CREATED);
    }
}
