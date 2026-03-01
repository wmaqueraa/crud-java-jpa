package com.demo.marcas.repository;

import com.demo.marcas.model.Marca;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MarcaRepository extends JpaRepository<Marca, Long> {


    // Métodos personalizados de búsqueda
    List<Marca> findByNombreContainingIgnoreCase(String nombre);

    @Query("SELECT p FROM Marca p WHERE p.precio <= ?1")
    List<Marca> buscarMarcasPorPrecioMaximo(Double precioMaximo);


}