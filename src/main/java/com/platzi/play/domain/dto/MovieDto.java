package com.platzi.play.domain.dto;

import com.platzi.play.domain.Genre;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record MovieDto(
        Long id,

        @NotBlank(message = "Debe ingresar un titulo para la pelicula")
        String title,

        @Positive(message = "La duración debe ser un número mayor a Cero")
        Integer duration,

        Genre genre,

        @PastOrPresent(message = "La fecha de lanzamiento debe ser anterior o igual a la actual")
        LocalDate releaseDate,

        @Min(value = 0, message = "El valor minimo de calificacion debe ser cero")
        @Max(value = 5, message = "El valor maximo de la calificacion debe ser cinco")
        Double rating,
        String state
) {
}
