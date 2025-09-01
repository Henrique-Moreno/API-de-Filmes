package com.app.filmesapi.modules.useCases;

import com.app.filmesapi.modules.entities.Filme;
import com.app.filmesapi.modules.repositories.FilmeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UpdateFilmeUseCase {

    @Autowired
    private FilmeRepository filmeRepository;

    public Filme execute(Long id, Filme filmeAtualizado) {
        Optional<Filme> filmeExistente = filmeRepository.findById(id);
        if (filmeExistente.isEmpty()) {
            throw new RuntimeException("Filme com ID " + id + " não encontrado");
        }

        Filme filme = filmeExistente.get();
        filme.setTitulo(filmeAtualizado.getTitulo());
        filme.setAno(filmeAtualizado.getAno());
        filme.setGenero(filmeAtualizado.getGenero());
        return filmeRepository.save(filme);
    }
}