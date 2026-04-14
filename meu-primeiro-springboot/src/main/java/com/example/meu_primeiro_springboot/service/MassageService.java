package com.example.meu_primeiro_springboot.service;

import com.example.meu_primeiro_springboot.repository.MassageRepository;
import org.springframework.stereotype.Service;

@Service
public class MassageService {

    private final MassageRepository massageRepository;

    public MassageService(MassageRepository massageRepository){
        this.massageRepository = massageRepository;
    }

    public String getMessage(){
        return massageRepository.getMessage();
    }

}
