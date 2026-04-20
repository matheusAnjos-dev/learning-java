package com.learning_java.gym.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class AvaliacaoFisicaDto {

    private Long alunoId;
    private BigDecimal peso;
    private BigDecimal altura;
    private BigDecimal bf;

}
