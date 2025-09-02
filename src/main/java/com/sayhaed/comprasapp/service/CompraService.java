package com.sayhaed.comprasapp.service;


import com.sayhaed.comprasapp.dto.CompraDTO;
import com.sayhaed.comprasapp.entity.Compra;

import java.time.LocalDate;
import java.util.List;

public interface CompraService {
    Compra registerCompra(CompraDTO compraDTO);
    List<Compra> getAllCompras();
    Compra getCompraById(int id);
    List<Compra> getComprasByFecha(LocalDate fecha);
    List<Compra> getComprasByDescripcion(String descripcion);
    List<Compra> getComprasByFechaAndDescripcion(LocalDate fecha, String descripcion);
    Compra updateCompra(int id, CompraDTO compraDTO);
}
