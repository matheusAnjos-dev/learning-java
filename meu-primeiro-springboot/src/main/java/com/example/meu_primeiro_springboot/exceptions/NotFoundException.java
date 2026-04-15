package com.example.meu_primeiro_springboot.exceptions;

public class NotFoundException extends  RuntimeException {
    public NotFoundException(String mensagem){
        super(mensagem);
    }
}
