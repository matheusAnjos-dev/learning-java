package com.learning_java.gym.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "avaliacoes_fisicas")
@NoArgsConstructor(force = true)
@AllArgsConstructor
@Getter
@Setter
@Builder


public class AvaliacoesFisicasEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private BigDecimal peso;
    @Column(nullable = false)
    private BigDecimal altura;
    @Column(nullable = false)
    private BigDecimal bf;





}
