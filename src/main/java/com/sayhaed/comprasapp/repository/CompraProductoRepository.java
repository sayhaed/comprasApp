package com.sayhaed.comprasapp.repository;

import com.sayhaed.comprasapp.entity.CompraProducto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface CompraProductoRepository extends JpaRepository<CompraProducto, Integer> {
    //Optional<CompraProducto> findById(int id); ya lo contiene JPA
    List<CompraProducto> findAllByCompra_FechaBetween(LocalDateTime start, LocalDateTime end);
    List<CompraProducto> findAllByCompra_Id(Integer id);
    List<CompraProducto> findAllByProducto_NombreContainingIgnoreCase(String nombre);
}
