package com.sayhaed.comprasapp.service;

import com.sayhaed.comprasapp.dto.CompraDTO;
import com.sayhaed.comprasapp.entity.Compra;
import com.sayhaed.comprasapp.exception.CompraNoEncontrada;
import com.sayhaed.comprasapp.repository.CompraRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Slf4j
@Service
public class CompraServiceImpl implements CompraService{
    @Autowired
    private CompraRepository compraRepository;


    @Override
    public Compra registerCompra(CompraDTO compraDTO) {
        Compra compra = new Compra();
        compra.setDescripcion(compraDTO.getDescripcion());
        log.info("Compra Registrada gg papa");
        return compraRepository.save(compra);
    }

    @Override
    public List<Compra> getAllCompras() {
        return compraRepository.findAll();
    }

    @Override
    public Compra getCompraById(int id) {
        return compraRepository.findById(id)
                .orElseThrow(() -> new CompraNoEncontrada("Compra con descripción no encontrada: " + id));
    }

    @Override
    public List<Compra> getComprasByFecha(LocalDate fecha) {
        LocalDateTime startOfDay = fecha.atStartOfDay();
        LocalDateTime endOfDay = fecha.atTime(LocalTime.MAX);
        return compraRepository.findAllByFechaBetween(startOfDay,endOfDay);
    }

    @Override
    public List<Compra> getComprasByDescripcion(String descripcion) {
        List<Compra> comprasDescripcion = compraRepository.findAllByDescripcionContainingIgnoreCase(descripcion);
        if(comprasDescripcion.isEmpty())
            throw new CompraNoEncontrada("Compra con descripción no encontrada: " + descripcion);
        return comprasDescripcion;
    }

    @Override
    public List<Compra> getComprasByFechaAndDescripcion(LocalDate fecha, String descripcion) {
       LocalDateTime startOfDay = fecha.atStartOfDay();
       LocalDateTime endOfDay = fecha.atTime(LocalTime.MAX);
       List<Compra> comprasDescFecha = compraRepository.findAllByFechaBetweenAndDescripcionContainingIgnoreCase(startOfDay,endOfDay,descripcion);
       if(comprasDescFecha.isEmpty())
           throw new CompraNoEncontrada("Compra con fecha y descripcion no encontrada: " + descripcion + "  " +fecha);
        return comprasDescFecha;
    }

    @Override
    public Compra updateCompra(int id, CompraDTO compraDTO) {
         Compra compra = getCompraById(id);
         compra.setDescripcion(compraDTO.getDescripcion());
         return compraRepository.save(compra);
    }
}
