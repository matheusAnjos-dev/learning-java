package com.learning_java.gym.repository;

import com.learning_java.gym.model.ExerciciosEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExerciciosRepository extends JpaRepository<ExerciciosEntity, Long> {

    List<ExerciciosEntity> findAllByGrupoMuscular(String grupoMuscular);
}
