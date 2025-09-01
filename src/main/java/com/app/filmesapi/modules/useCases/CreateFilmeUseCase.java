package com.app.filmesapi.modules.useCases;

import com.app.filmesapi.modules.entities.Filme;
import com.app.filmesapi.modules.repositories.FilmeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CreateFilmeUseCase {

    @Autowired
    private FilmeRepository filmeRepository;

    public Filme execute(Filme filme) {
        return filmeRepository.save(filme);
    }
}
