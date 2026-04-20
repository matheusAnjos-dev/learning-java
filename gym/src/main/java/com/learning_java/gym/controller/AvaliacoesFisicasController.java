package com.learning_java.gym.controller;

import com.learning_java.gym.dto.AvaliacaoFisicaDto;
import com.learning_java.gym.service.AvaliacaoFisicaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("v1/avaliacoes")
@RequiredArgsConstructor
public class AvaliacoesFisicasController {
    private final AvaliacaoFisicaService avaliacaoFisicaService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void criarAvaliacaoFisica(@RequestBody AvaliacaoFisicaDto avaliacaoFisicaDto) throws Exception {
        avaliacaoFisicaService.criarAvaliacaoFisica(avaliacaoFisicaDto);

    }
}
