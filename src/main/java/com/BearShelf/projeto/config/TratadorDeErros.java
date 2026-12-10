package com.BearShelf.projeto.config.config;


import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

@RestControllerAdvice
public class TratadorDeErros {

    // Duas requisições simultâneas passam no "exists" e o banco barra a segunda
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseStatusException conflito(DataIntegrityViolationException erro) {
        return new ResponseStatusException(HttpStatus.CONFLICT,
                "Conflito: o registro já existe ou viola uma restrição do banco");
    }
}

