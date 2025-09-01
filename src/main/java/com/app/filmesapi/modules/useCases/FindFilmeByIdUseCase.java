package com.app.filmesapi.modules.useCases;

import com.app.filmesapi.modules.entities.Filme;
import com.app.filmesapi.modules.repositories.FilmeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class FindFilmeByIdUseCase {

    @Autowired
    private FilmeRepository filmeRepository;

    public Filme execute(Long id) {
        Optional<Filme> filme = filmeRepository.findById(id);
        if (filme.isEmpty()) {
            throw new RuntimeException("Filme com ID " + id + " não encontrado");
        }
        return filme.get();
    }
}
