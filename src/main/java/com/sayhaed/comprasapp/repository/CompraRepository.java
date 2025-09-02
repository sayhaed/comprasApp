package com.sayhaed.comprasapp.repository;

import com.sayhaed.comprasapp.entity.Compra;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CompraRepository extends JpaRepository<Compra, Integer> { ;
    List<Compra> findAllByFechaBetween(LocalDateTime start, LocalDateTime end);
    List<Compra> findAllByDescripcionContainingIgnoreCase(String descripcion);
    List<Compra> findAllByFechaBetweenAndDescripcionContainingIgnoreCase(LocalDateTime start, LocalDateTime end, String descripcion);
}
