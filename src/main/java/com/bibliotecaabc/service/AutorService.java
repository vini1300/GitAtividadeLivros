package com.bibliotecaabc.service;

import com.bibliotecaabc.model.Autor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AutorService {
    private final List<Autor> lista = new ArrayList<>();
    private int idAtual = 1;

    public List<Autor> findAll() {
        return lista;
    }

    public Autor findById(Integer id) {
        return lista.stream().filter(a -> a.getId().equals(id)).findFirst().orElse(null);
    }

    public Autor save(Autor autor) {
        autor.setId(idAtual++);
        lista.add(autor);
        return autor;
    }

    public Autor update(Integer id, Autor novo) {
        Autor existente = findById(id);
        if (existente != null) {
            existente.setNome(novo.getNome());
            existente.setCpf(novo.getCpf());
            existente.setIdade(novo.getIdade());
            return existente;
        }
        return null;
    }

    public boolean delete(Integer id) {
        return lista.removeIf(a -> a.getId().equals(id));
    }
}
