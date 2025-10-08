package com.sayhaed.comprasapp.service;

import com.sayhaed.comprasapp.dto.CompraProductoDTO;
import com.sayhaed.comprasapp.entity.Compra;
import com.sayhaed.comprasapp.entity.CompraProducto;
import com.sayhaed.comprasapp.entity.Producto;
import com.sayhaed.comprasapp.exception.CompraNoEncontrada;
import com.sayhaed.comprasapp.exception.ProductoIdNoEncontrado;
import com.sayhaed.comprasapp.repository.CompraProductoRepository;
import com.sayhaed.comprasapp.repository.CompraRepository;
import com.sayhaed.comprasapp.repository.ProductoRepository;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.ILoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class CompraProductoServiceImpl implements CompraProductoService{

    private final CompraProductoRepository compraProductoRepository;
    private final CompraRepository compraRepository;
    private final ProductoRepository productoRepository;

    public CompraProductoServiceImpl(CompraProductoRepository compraProductoRepository,
                                     CompraRepository compraRepository,
                                     ProductoRepository productoRepository) {
        this.compraProductoRepository = compraProductoRepository;
        this.compraRepository = compraRepository;
        this.productoRepository = productoRepository;
    }

    @Override
    public CompraProducto registerCompraProducto(CompraProductoDTO dto) {
        Compra compra = compraRepository.findById(dto.getCompraId())
                .orElseThrow(() -> new CompraNoEncontrada("Compra con id " + dto.getCompraId() + " no encontrada"));

        Producto producto = productoRepository.findById(dto.getProductoId())
                .orElseThrow(() -> new ProductoIdNoEncontrado("Producto con id " + dto.getProductoId() + " no encontrado"));

        CompraProducto compraProducto = new CompraProducto();
        compraProducto.setCompra(compra);
        compraProducto.setProducto(producto);
        compraProducto.setCantidad(dto.getCantidad());

        log.info("Se agregó la compra del producto '{}' en cantidad {}", producto.getNombre(), dto.getCantidad());
        return compraProductoRepository.save(compraProducto);
    }


    @Override
    public List<CompraProducto> getAllCompras() {
        return compraProductoRepository.findAll();
    }

    @Override
    public Optional<CompraProducto> getCompraProductoById(int id) {
        return compraProductoRepository.findById(id);
    }

    @Override
    public List<CompraProducto> getCompraProductosByCompra(Compra compra) {
        return compraProductoRepository.findAllByCompra_Id(compra.getId());
    }

    @Override
    public List<CompraProducto> getCompraProductosByProducto(Producto producto) {
        return compraProductoRepository.findAllByProducto_NombreContainingIgnoreCase(producto.getNombre());
    }


    @Override
    public List<CompraProducto> getCompraProductoByFecha(LocalDate fecha) {
        LocalDateTime startOfDay = fecha.atStartOfDay();
        LocalDateTime endOfDay = fecha.atTime(LocalTime.MAX);
        List<CompraProducto> compraProductos = compraProductoRepository.findAllByCompra_FechaBetween(startOfDay,endOfDay);
        if(compraProductos.isEmpty())
            throw new CompraNoEncontrada("Compra con fecha no encontrada");
        return compraProductos;
    }

    @Override
    public List<CompraProducto> getCompraProductoBetweenFechas(LocalDate sFecha, LocalDate eFecha) {
        LocalDateTime startOfDay = sFecha.atStartOfDay();
        LocalDateTime endOfDay = eFecha.atTime(LocalTime.MAX);
        List<CompraProducto> compraProductos = compraProductoRepository.findAllByCompra_FechaBetween(startOfDay,endOfDay);
        if(compraProductos.isEmpty())
            throw new CompraNoEncontrada("Compra con fecha no encontrada");
        return compraProductos;
    }

    @Override
    public CompraProducto updateCompraProducto(int id, CompraProductoDTO dto) {
        CompraProducto existente = compraProductoRepository.findById(id)
                .orElseThrow(() -> new CompraNoEncontrada("CompraProducto con id " + id + " no encontrado"));

        Compra compra = compraRepository.findById(dto.getCompraId())
                .orElseThrow(() -> new CompraNoEncontrada("Compra con id " + dto.getCompraId() + " no encontrada"));

        Producto producto = productoRepository.findById(dto.getProductoId())
                .orElseThrow(() -> new ProductoIdNoEncontrado("Producto con id " + dto.getProductoId() + " no encontrado"));

        existente.setCompra(compra);
        existente.setProducto(producto);
        existente.setCantidad(dto.getCantidad());

        return compraProductoRepository.save(existente);
    }

}
