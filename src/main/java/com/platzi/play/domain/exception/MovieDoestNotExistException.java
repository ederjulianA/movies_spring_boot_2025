package com.platzi.play.domain.exception;

public class MovieDoestNotExistException extends RuntimeException {
    public MovieDoestNotExistException(long id)
    {
        super("La pelicula con el id "+id+ " no existe");
    }
}
