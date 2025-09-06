package com.example.ejercicio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    //Buscar por nombre
    List<Product> findByNombre(String nombre);

    //Buscar productos con precio mayor al indicado
    List<Product> findByPrecioGreaterThan(double precio);

    //JPQL
    @Query("SELECT p FROM Product p WHERE LOWER(p.nombre) LIKE LOWER(CONCAT('%',:nombre,'%'))")
    List<Product> buscarPorName(@Param("nombre") String nombre);

}
