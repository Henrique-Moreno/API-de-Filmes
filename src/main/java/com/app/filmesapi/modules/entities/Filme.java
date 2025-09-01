package com.app.filmesapi.modules.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.time.Year;

@Entity(name = "Filme")
@Data
public class Filme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O título é obrigatório")
    @Size(max = 255, message = "O título não pode exceder 255 caracteres")
    private String titulo;

    @NotNull(message = "O ano é obrigatório")
    @PastOrPresent(message = "O ano não pode ser futuro")
    private Year ano;

    @NotBlank(message = "O gênero é obrigatório")
    @Size(max = 100, message = "O gênero não pode exceder 100 caracteres")
    private String genero;

    @CreationTimestamp
    private LocalDateTime createAt;
}