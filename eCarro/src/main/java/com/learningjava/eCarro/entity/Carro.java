package com.learningjava.eCarro.entity;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Carro {
    private String nome;
    private String marca;
    private String modelo;
}
