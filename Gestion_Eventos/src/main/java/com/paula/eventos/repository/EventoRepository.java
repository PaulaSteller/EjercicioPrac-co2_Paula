/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.paula.eventos.repository;

/**
 *
 * @author paulasteller
 */
import com.paula.eventos.domain.Evento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface EventoRepository extends JpaRepository<Evento, Long> {

    // Buscar eventos activos
    List<Evento> findByActivoTrue();

    // Contar eventos activos
    long countByActivoTrue();

    // Buscar eventos por rango de fechas
    List<Evento> findByFechaBetween(LocalDate inicio, LocalDate fin);

    // Buscar eventos por nombre (ignora mayúsculas/minúsculas)
    List<Evento> findByNombreContainingIgnoreCase(String nombre);
}
