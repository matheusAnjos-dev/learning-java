package com.learning_java.gym.controller;

import com.learning_java.gym.dto.AlunoDto;
import com.learning_java.gym.model.AvaliacoesFisicasEntity;
import com.learning_java.gym.service.AlunoService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("v1/alunos")
@RequiredArgsConstructor
public class AlunoController {

    private final AlunoService alunoService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void criarAluno(@RequestBody AlunoDto alunoDto){
        alunoService.criarAluno(alunoDto);
    }

    @GetMapping("/{alunoId}/avaliacao")
    public AvaliacoesFisicasEntity getAlunoAvaliacao(@PathVariable Long alunoId){
        return alunoService.getAlunoAvaliacao(alunoId);
    }
}
