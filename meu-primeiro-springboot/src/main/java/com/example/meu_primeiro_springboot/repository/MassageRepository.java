package com.example.meu_primeiro_springboot.repository;

import org.springframework.stereotype.Repository;

@Repository
public class MassageRepository {
    public String getMessage(){
        return "Repository Message";
    }

}
