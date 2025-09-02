package com.sayhaed.comprasapp.service;

import com.sayhaed.comprasapp.dto.CompraProductoDTO;
import com.sayhaed.comprasapp.entity.Compra;
import com.sayhaed.comprasapp.entity.CompraProducto;
import com.sayhaed.comprasapp.entity.Producto;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CompraProductoService {
    CompraProducto registerCompraProducto(CompraProductoDTO compraProductoDTO);
    List<CompraProducto> getAllCompras();
    Optional<CompraProducto> getCompraProductoById(int id);
    List<CompraProducto> getCompraProductosByCompra(Compra compra);
    List<CompraProducto> getCompraProductosByProducto(Producto producto);
    CompraProducto updateCompraProducto(int id, CompraProductoDTO compraProductoDTO);
    List<CompraProducto> getCompraProductoByFecha(LocalDate fecha);
    List<CompraProducto> getCompraProductoBetweenFechas(LocalDate sFecha,LocalDate eFecha);
}
