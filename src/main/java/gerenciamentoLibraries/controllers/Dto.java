package gerenciamentoLibraries.controllers;

import gerenciamentoLibraries.domain.Acervo;

import java.time.LocalDateTime;

public record Dto(
        String nomeObra,
        String nomeAutor,
        String editora,
        LocalDateTime dataCriacao,
        LocalDateTime dataAtualizacao,
        Long id,
        String genero,
        String registro,
        String idioma,
        String sinopse,
        Acervo.StatusItem statusItem


) {
}
