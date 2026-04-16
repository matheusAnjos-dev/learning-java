package com.lerningjava.gestao_custos.controller;

import com.lerningjava.gestao_custos.entity.Despesa;
import com.lerningjava.gestao_custos.erro_messages.ErrorMessage;
import com.lerningjava.gestao_custos.useCases.BuscarDespesaUseCase;
import com.lerningjava.gestao_custos.useCases.CadastroDespesaUseCase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RequestMapping("/gestao")
@RestController
public class GestaoDespesaController {

    @Autowired
    CadastroDespesaUseCase cadastroDespesaUseCase;

    @Autowired
    BuscarDespesaUseCase buscarDespesaUseCase;

    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestBody Despesa despesa){

        try {
            var result = cadastroDespesaUseCase.execute(despesa);
            return ResponseEntity.ok(result);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(new ErrorMessage(e.getMessage(), "VALIDATION_ERROR"));
        }

    }
    @GetMapping("/{username}")
    public List<Despesa> findByUsernameAndData(@PathVariable String username, @RequestParam(required = false) LocalDate data){
        return buscarDespesaUseCase.execute(username, data);

    }

}
