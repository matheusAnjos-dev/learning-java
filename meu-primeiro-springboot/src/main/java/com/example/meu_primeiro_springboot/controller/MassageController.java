package com.example.meu_primeiro_springboot.controller;

import com.example.meu_primeiro_springboot.service.MassageService;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api")
public class MassageController {

    private final MassageService massageService;

    public MassageController(MassageService massageService){
        this.massageService = massageService;
    }

    @GetMapping("/message")
    public String getMessage() {
        return massageService.getMessage();
    }
}
