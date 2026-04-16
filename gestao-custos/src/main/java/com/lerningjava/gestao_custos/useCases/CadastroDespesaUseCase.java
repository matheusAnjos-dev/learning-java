package com.lerningjava.gestao_custos.useCases;

import com.lerningjava.gestao_custos.entity.Despesa;
import com.lerningjava.gestao_custos.repository.DespesaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CadastroDespesaUseCase {

    @Autowired
    private DespesaRepository despesaRepository;

    public Despesa execute(Despesa despesa) {
        if(despesa.getCategoria() == null || despesa.getData() == null
                || despesa.getDescricao() == null
                || despesa.getValor() == null
                || despesa.getUsername() == null)
        {
            throw new IllegalArgumentException("Todos os campos são obrigatórios");
        }
        despesa = despesaRepository.save(despesa);
        return despesa;
    }
}
