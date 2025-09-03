package com.controlefinanceiro.controlefinanceiro.service;
import com.controlefinanceiro.controlefinanceiro.model.Transacao;
import com.controlefinanceiro.controlefinanceiro.repository.TransacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RelatorioService {

    @Autowired
    private TransacaoRepository transacaoRepository;

    public double calcularSaldoTotal() {
        List<Transacao> transacoes = transacaoRepository.findAll();
        double totalReceitas = transacoes.stream()
                .filter(t -> "RECEITA".equalsIgnoreCase(t.getTipo()))
                .mapToDouble(Transacao::getValor)
                .sum();
        double totalDespesas = transacoes.stream()
                .filter(t -> "DESPESA".equalsIgnoreCase(t.getTipo()))
                .mapToDouble(Transacao::getValor)
                .sum();
        return totalReceitas - totalDespesas;
    }
}
