package com.s1_full_stack.demo;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/tareas")
public class TareaController {
    private final List<Tarea> tareas = new ArrayList<>();
    private final AtomicLong contador = new AtomicLong();

    public TareaController() {
        tareas.add(new Tarea(contador.incrementAndGet(), "Aprender Spring Boot", false));
        tareas.add(new Tarea(contador.incrementAndGet(), "Configurar NetBeans", true));
    }

    @GetMapping
    public List<Tarea> listar() {
        return tareas;
    }

    @GetMapping("/{id}")
    public Tarea obtener(@PathVariable Long id) {
        return tareas.stream()
            .filter(t -> t.getId().equals(id))
            .findFirst()
            .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));
    }

    @PostMapping
    public Tarea crear(@RequestBody Tarea nueva) {
        nueva.setId(contador.incrementAndGet());
        tareas.add(nueva);
        return nueva;
    }
}