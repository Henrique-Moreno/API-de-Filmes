package com.app.filmesapi.modules.useCases;

import com.app.filmesapi.modules.entities.Filme;
import com.app.filmesapi.modules.repositories.FilmeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListFilmeUseCase {

    @Autowired
    private FilmeRepository filmeRepository;

    public List<Filme> execute() {
        return filmeRepository.findAll();
    }
}