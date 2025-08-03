package com.bibliotecaabc.controller;

import com.bibliotecaabc.model.Biblioteca;
import com.bibliotecaabc.service.BibliotecaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bibliotecas")
public class BibliotecaController {

    private final BibliotecaService service;

    public BibliotecaController(BibliotecaService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Biblioteca>> listar() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Biblioteca> buscar(@PathVariable Integer id) {
        Biblioteca b = service.findById(id);
        return b != null ? ResponseEntity.ok(b) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Biblioteca> salvar(@RequestBody Biblioteca b) {
        return ResponseEntity.ok(service.save(b));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Biblioteca> atualizar(@PathVariable Integer id, @RequestBody Biblioteca b) {
        Biblioteca atualizado = service.update(id, b);
        return atualizado != null ? ResponseEntity.ok(atualizado) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Integer id) {
        return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
