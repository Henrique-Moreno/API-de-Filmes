package com.app.filmesapi.modules.repositories;

import com.app.filmesapi.modules.entities.Filme;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FilmeRepository extends JpaRepository<Filme, Long> {

    Optional<Filme> findByTitulo(String titulo);

    List<Filme> findByGeneroContainingIgnoreCase(String genero);

    @Query("SELECT f FROM Filme f WHERE f.ano = ?1")
    Optional<Filme> findByAno(Integer ano);

}
