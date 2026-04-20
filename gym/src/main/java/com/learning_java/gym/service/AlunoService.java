package com.learning_java.gym.service;

import com.learning_java.gym.dto.AlunoDto;
import com.learning_java.gym.model.AlunoEntity;
import com.learning_java.gym.model.AvaliacoesFisicasEntity;
import com.learning_java.gym.repository.AlunoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AlunoService {
    private final AlunoRepository alunoRepository;

    public void criarAluno(AlunoDto alunoDto){
        AlunoEntity aluno = alunoRepository.findByUsername(alunoDto.getNome())
                .orElse(null);

        if(aluno != null){
            throw new RuntimeException("Aluno já existe");
        }

        alunoRepository.save(AlunoEntity.builder()
                        .nome(alunoDto.getNome())
                        .username(alunoDto.getUsername())
                        .build());

    }

    public AvaliacoesFisicasEntity getAlunoAvaliacao(Long alunoId) throws RuntimeException {
        AlunoEntity aluno = alunoRepository.findById(alunoId)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));

        AvaliacoesFisicasEntity avaliacao = aluno.getAvaliacoesFisicas();
        if(avaliacao == null){
            throw new RuntimeException("Avaliação física não encontrada para o aluno");
        }
        return avaliacao;
    }
}
