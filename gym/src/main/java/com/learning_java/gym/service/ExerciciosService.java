package com.learning_java.gym.service;

import com.learning_java.gym.dto.ExercicioDto;
import com.learning_java.gym.model.ExerciciosEntity;
import com.learning_java.gym.repository.ExerciciosRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExerciciosService{

    private final ExerciciosRepository exerciciosRepository;


    public List<ExerciciosEntity> findAll(){
        return exerciciosRepository.findAll();
    }

    public void save(ExercicioDto exercicioDto){
        exerciciosRepository.save(ExerciciosEntity.builder()
                .nome(exercicioDto.getNome())
                .grupoMuscular(exercicioDto.getGrupoMuscular())
                .build());
    }

    public List<ExerciciosEntity> findAllByGrupoMuscular(String grupoMuscular){
        return exerciciosRepository.findAllByGrupoMuscular(grupoMuscular);
    }

}
