package com.learning_java.gym.controller;

import com.learning_java.gym.dto.ExercicioDto;
import com.learning_java.gym.model.ExerciciosEntity;
import com.learning_java.gym.service.ExerciciosService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.swing.text.html.parser.Entity;
import java.util.List;

@RestController
@RequestMapping("/v1")
@RequiredArgsConstructor
public class ExerciciosController {
    private final ExerciciosService exerciciosService;

    @GetMapping("/exercicios")
    @ResponseStatus(HttpStatus.OK)
    public List<ExerciciosEntity> findAll(){
        return exerciciosService.findAll();
    }

    @PostMapping("/exercicios")
    @ResponseStatus(HttpStatus.CREATED)
    public void saveExercicio( @RequestBody ExercicioDto exercicioDto){
        exerciciosService.save(exercicioDto);
    }

    @GetMapping("/grupos/{grupoMuscular}")
    @ResponseStatus(HttpStatus.OK)
    public List<ExerciciosEntity> findAllByGrupoMuscular(@PathVariable String grupoMuscular){
        return exerciciosService.findAllByGrupoMuscular(grupoMuscular);
    }
}
