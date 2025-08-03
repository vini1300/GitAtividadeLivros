package com.bibliotecaabc.service;

import com.bibliotecaabc.model.Editora;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EditoraService {
    private final List<Editora> lista = new ArrayList<>();
    private int idAtual = 1;

    public List<Editora> findAll() {
        return lista;
    }

    public Editora findById(Integer id) {
        return lista.stream().filter(e -> e.getId().equals(id)).findFirst().orElse(null);
    }

    public Editora save(Editora editora) {
        editora.setId(idAtual++);
        lista.add(editora);
        return editora;
    }

    public Editora update(Integer id, Editora nova) {
        Editora existente = findById(id);
        if (existente != null) {
            existente.setNome(nova.getNome());
            existente.setEndereco(nova.getEndereco());
            existente.setTelefone(nova.getTelefone());
            return existente;
        }
        return null;
    }

    public boolean delete(Integer id) {
        return lista.removeIf(e -> e.getId().equals(id));
    }
}
