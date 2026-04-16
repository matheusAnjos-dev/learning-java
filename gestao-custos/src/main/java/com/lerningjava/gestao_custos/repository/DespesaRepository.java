package com.lerningjava.gestao_custos.repository;

import com.lerningjava.gestao_custos.entity.Despesa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
//Passa a Entity e o tipo do ID
public interface DespesaRepository extends JpaRepository<Despesa, UUID> {

    List<Despesa> findByUsername(String username);
    List<Despesa> findByUsernameAndData(String usernmae, LocalDate data);
}
