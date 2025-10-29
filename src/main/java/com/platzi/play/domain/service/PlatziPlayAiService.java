package com.platzi.play.domain.service;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;
import org.springframework.beans.factory.annotation.Value;

@AiService
public interface PlatziPlayAiService {

    @UserMessage("""
            Genera un saludo de bienvenida a la plataforma de gestión de Peliculas {{plataform}}.
            Usa menos de 120 caracteres y hazlo con el estilo de platzi.
            """)
    String generateGreeting(@Value("plataform") String plataform);


    @SystemMessage("""
            Eres un experto en cine que recomienda peliculas personalizadas según los gustos del usuario.
            Debes recomendar máximo 3 peliculas.
            No inluyas pelicuals que  estén por fuera de la plataforma PlatziPlay 
            """)
    String generateMovieSuggestions(@UserMessage  String userMessage);
}
