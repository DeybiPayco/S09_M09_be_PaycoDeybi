package com.soundwave.soundwave_api.controller;

import com.soundwave.soundwave_api.model.Videojuego;
import com.soundwave.soundwave_api.service.VideojuegoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/videojuegos")
@CrossOrigin(origins = "http://localhost:4200")
public class VideojuegoController {

    @Autowired
    private VideojuegoService service;

    @GetMapping
    public List<Videojuego> listar() {
        return service.listar();
    }

    @PostMapping
    public Videojuego crear(@RequestBody Videojuego v) {
        return service.guardar(v);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Videojuego> actualizar(@PathVariable Integer id, @RequestBody Videojuego v) {
        return service.buscarPorId(id)
                .map(existing -> ResponseEntity.ok(service.actualizar(id, v)))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
