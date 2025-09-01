package com.app.filmesapi.modules.useCases;

import com.app.filmesapi.modules.entities.Filme;
import com.app.filmesapi.modules.repositories.FilmeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecommendFilmeByGeneroUseCase {

    @Autowired
    private FilmeRepository filmeRepository;

    public List<Filme> execute(String genero) {
        if (genero == null || genero.trim().isEmpty()) {
            throw new IllegalArgumentException("O gênero não pode ser vazio");
        }
        List<Filme> filmes = filmeRepository.findByGeneroContainingIgnoreCase(genero);
        if (filmes.isEmpty()) {
            throw new RuntimeException("Nenhum filme encontrado para o gênero " + genero);
        }
        return filmes;
    }
}
