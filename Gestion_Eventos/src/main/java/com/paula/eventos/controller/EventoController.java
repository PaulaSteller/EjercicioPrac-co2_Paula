/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.paula.eventos.controller;

/**
 *
 * @author paulasteller
 */
import com.paula.eventos.domain.Evento;
import com.paula.eventos.service.EventoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/eventos")
public class EventoController {

    private final EventoService eventoService;

    public EventoController(EventoService eventoService) {
        this.eventoService = eventoService;
    }

    @GetMapping
    public String listarEventos(Model model) {
        List<Evento> eventos = eventoService.getEventos();
        model.addAttribute("eventos", eventos);
        return "evento/eventos"; 
    }

    @GetMapping("/activos")
    public String listarEventosActivos(Model model) {
        List<Evento> activos = eventoService.buscarPorEstadoActivo();
        model.addAttribute("eventos", activos);
        return "evento/eventos";
    }

    @GetMapping("/fechas")
    public String listarPorRangoFechas(@RequestParam LocalDate inicio,
                                       @RequestParam LocalDate fin,
                                       Model model) {
        List<Evento> eventos = eventoService.buscarPorRangoFechas(inicio, fin);
        model.addAttribute("eventos", eventos);
        return "evento/eventos";
    }

    @GetMapping("/buscar")
    public String buscarPorNombre(@RequestParam String nombre, Model model) {
        List<Evento> eventos = eventoService.buscarPorNombre(nombre);
        model.addAttribute("eventos", eventos);
        return "evento/eventos";
    }

    @GetMapping("/activos/count")
    public String contarEventosActivos(Model model) {
        long total = eventoService.contarEventosActivos();
        model.addAttribute("conteo", total);
        return "evento/resultConteo";
    }

    @PostMapping
    public String guardarEvento(@ModelAttribute Evento evento) {
        eventoService.save(evento);
        return "redirect:/eventos";
    }

    @DeleteMapping("/{id}")
    public String eliminarEvento(@PathVariable Long id) {
        eventoService.delete(id);
        return "redirect:/eventos";
    }
}
