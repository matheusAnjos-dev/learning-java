package com.learning_java.gym.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@ToString

public class ExercicioDto {
    private String nome;
    private String grupoMuscular;
}
