package com.example.ejercicio.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    //Buscar por nombre
    List<Product> findByNombre(String nombre);

    //Buscar productos con precio mayor al indicado
    List<Product> findByPrecioGreaterThan(double precio);

    //
}
