package com.learning_java.gym.service;

import com.learning_java.gym.dto.AvaliacaoFisicaDto;
import com.learning_java.gym.model.AlunoEntity;
import com.learning_java.gym.model.AvaliacoesFisicasEntity;
import com.learning_java.gym.repository.AlunoRepository;
import com.learning_java.gym.repository.AvaliacoesFisicasRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AvaliacaoFisicaService {
    private final AlunoRepository alunoRepository;
    private final AvaliacoesFisicasRepository avaliacoesFisicasRepository;

    public void criarAvaliacaoFisica(AvaliacaoFisicaDto avaliacaoFisicaDto) throws Exception {
        AlunoEntity aluno = alunoRepository.findById(avaliacaoFisicaDto.getAlunoId())
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));

        AvaliacoesFisicasEntity avaliacoesFisica = aluno.getAvaliacoesFisicas();
        if(avaliacoesFisica != null){
            throw new Exception("Avaliação fisica já cadastrada para este aluno");
        }

        avaliacoesFisica = AvaliacoesFisicasEntity.builder()
                .peso(avaliacaoFisicaDto.getPeso())
                .altura(avaliacaoFisicaDto.getAltura())
                .bf(avaliacaoFisicaDto.getBf())
                .build();

        aluno.setAvaliacoesFisicas(avaliacoesFisica);
        alunoRepository.save(aluno);
    }



}
