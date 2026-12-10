package com.BearShelf.projeto.dto;

import java.io.Serializable;
import java.time.LocalDateTime;

public record LeituraResponse(
        int usuarioId,
        int livroId,
        String titulo,
        int paginaAtual,
        int totalPaginas,
        LocalDateTime ultimoAcesso) implements Serializable{

        private static final long serialVersionUID = 1L;
}