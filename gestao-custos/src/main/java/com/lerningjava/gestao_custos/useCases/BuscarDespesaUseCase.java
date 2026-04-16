package com.lerningjava.gestao_custos.useCases;

import com.lerningjava.gestao_custos.entity.Despesa;
import com.lerningjava.gestao_custos.repository.DespesaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class BuscarDespesaUseCase {


    @Autowired
    private DespesaRepository despesaRepository;

    public List<Despesa> execute(String username, LocalDate data){
        List<Despesa> despesas;
        if(data == null){
            despesas = despesaRepository.findByUsername(username);
        }
        else
        {
            despesas = despesaRepository.findByUsernameAndData(username, data);
        }
        return despesas;
    }

}
