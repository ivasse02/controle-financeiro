package com.controlefinanceiro.controlefinanceiro.repository;

import com.controlefinanceiro.controlefinanceiro.model.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransacaoRepository extends JpaRepository<Transacao, Long> {
}