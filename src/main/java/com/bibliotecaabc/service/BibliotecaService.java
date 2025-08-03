package com.bibliotecaabc.service;

import com.bibliotecaabc.model.Biblioteca;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BibliotecaService {
    private List<Biblioteca> lista = new ArrayList<>();
    private int idAtual = 1;

    public List<Biblioteca> findAll() {
        return lista;
    }

    public Biblioteca findById(Integer id) {
        return lista.stream().filter(b -> b.getId().equals(id)).findFirst().orElse(null);
    }

    public Biblioteca save(Biblioteca biblio) {
        biblio.setId(idAtual++);
        lista.add(biblio);
        return biblio;
    }

    public Biblioteca update(Integer id, Biblioteca nova) {
        Biblioteca existente = findById(id);
        if (existente != null) {
            existente.setNome(nova.getNome());
            existente.setTelefone(nova.getTelefone());
            return existente;
        }
        return null;
    }

    public boolean delete(Integer id) {
        return lista.removeIf(b -> b.getId().equals(id));
    }
}
