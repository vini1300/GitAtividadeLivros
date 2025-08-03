package com.bibliotecaabc.service;

import com.bibliotecaabc.model.Livro;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LivroService {
    private final List<Livro> lista = new ArrayList<>();
    private int idAtual = 1;

    public List<Livro> findAll() {
        return lista;
    }

    public Livro findById(Integer id) {
        return lista.stream().filter(l -> l.getId().equals(id)).findFirst().orElse(null);
    }

    public Livro save(Livro livro) {
        livro.setId(idAtual++);
        lista.add(livro);
        return livro;
    }

    public Livro update(Integer id, Livro novo) {
        Livro existente = findById(id);
        if (existente != null) {
            existente.setIssn(novo.getIssn());
            existente.setTitulo(novo.getTitulo());
            existente.setSinopse(novo.getSinopse());
            existente.setAno(novo.getAno());
            existente.setNumeroPaginas(novo.getNumeroPaginas());
            return existente;
        }
        return null;
    }

    public boolean delete(Integer id) {
        return lista.removeIf(l -> l.getId().equals(id));
    }
}
