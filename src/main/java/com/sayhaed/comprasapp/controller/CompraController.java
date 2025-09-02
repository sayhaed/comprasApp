package com.sayhaed.comprasapp.controller;

import com.sayhaed.comprasapp.dto.CompraDTO;
import com.sayhaed.comprasapp.dto.CompraResponseDTO;
import com.sayhaed.comprasapp.entity.Compra;
import com.sayhaed.comprasapp.service.CompraService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("api/compras")
public class CompraController {
    private CompraService compraService;

    public CompraController(CompraService compraService) {
        this.compraService = compraService;
    }

    @GetMapping
    public ResponseEntity<List<Compra>> getAllCompras(){
        List<Compra> compras = compraService.getAllCompras();
        return ResponseEntity.ok(compras);
    }

    @PostMapping
    public ResponseEntity<CompraResponseDTO> registerCompra(@Valid @RequestBody CompraDTO compraDTO){
        Compra compra = compraService.registerCompra(compraDTO);
        CompraResponseDTO compraResponseDTO = new CompraResponseDTO();
        compraResponseDTO.setDescripcion(compra.getDescripcion());
        compraResponseDTO.setFecha(compra.getFecha());
        return new ResponseEntity<>(compraResponseDTO,HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Compra> getCompraById(@PathVariable int id){
        Compra compra = compraService.getCompraById(id);
        return ResponseEntity.ok(compra);
    }
    //comprasdescrippcion
    @GetMapping("descripcion/{descripcion}")
    public ResponseEntity<List<Compra>> getAllComprasByDescripcion(@PathVariable String descripcion){
        List<Compra> compras = compraService.getComprasByDescripcion(descripcion);
        return ResponseEntity.ok(compras);
    }
    //comprasfechadescripcion
    @GetMapping("/filtrar")
    public ResponseEntity<List<Compra>> getAllComprasByDescripcionAndFecha(@RequestParam String descripcion, @RequestParam LocalDate fecha){
        List<Compra> compras = compraService.getComprasByFechaAndDescripcion(fecha,descripcion);
        return ResponseEntity.ok(compras);
    }

    @GetMapping("/fecha")
    public ResponseEntity<List<Compra>> getComprasPorFecha(@RequestParam LocalDate fecha) {
        List<Compra> compras = compraService.getComprasByFecha(fecha);
        return ResponseEntity.ok(compras);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CompraResponseDTO> updateCompra(@PathVariable int id,@Valid @RequestBody CompraDTO compraDTO ){
        Compra compraUpdated = compraService.updateCompra(id,compraDTO);
        CompraResponseDTO compraResponseDTO = new CompraResponseDTO();
        compraResponseDTO.setFecha(compraUpdated.getFecha());
        compraResponseDTO.setDescripcion(compraUpdated.getDescripcion());
        return ResponseEntity.ok(compraResponseDTO);
    }

}
