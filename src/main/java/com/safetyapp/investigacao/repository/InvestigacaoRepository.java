package com.safetyapp.investigacao.repository;

import com.safetyapp.investigacao.model.Investigacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InvestigacaoRepository extends JpaRepository<Investigacao, Long> {
}