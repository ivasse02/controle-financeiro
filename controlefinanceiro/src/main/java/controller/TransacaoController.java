package com.controlefinanceiro.controlefinanceiro.controller;

import com.controlefinanceiro.controlefinanceiro.model.Transacao;
import com.controlefinanceiro.controlefinanceiro.repository.TransacaoRepository;
import com.controlefinanceiro.controlefinanceiro.service.RelatorioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transacoes")
public class TransacaoController {

    @Autowired
    private TransacaoRepository transacaoRepository;

    @Autowired
    private RelatorioService relatorioService;

    // Método para criar uma nova transação (POST)
    @PostMapping
    public Transacao criarTransacao(@RequestBody Transacao transacao) {
        return transacaoRepository.save(transacao);
    }

    // Método para listar todas as transações (GET)
    @GetMapping
    public List<Transacao> listarTransacoes() {
        return transacaoRepository.findAll();
    }

    // Método para atualizar uma transação (PUT)
    @PutMapping("/{id}")
    public Transacao atualizarTransacao(@PathVariable Long id, @RequestBody Transacao transacaoAtualizada) {
        return transacaoRepository.findById(id)
                .map(transacao -> {
                    transacao.setDescricao(transacaoAtualizada.getDescricao());
                    transacao.setValor(transacaoAtualizada.getValor());
                    transacao.setTipo(transacaoAtualizada.getTipo());
                    transacao.setData(transacaoAtualizada.getData());
                    return transacaoRepository.save(transacao);
                })
                .orElseGet(() -> {
                    transacaoAtualizada.setId(id);
                    return transacaoRepository.save(transacaoAtualizada);
                });
    }

    // Método para deletar uma transação (DELETE)
    @DeleteMapping("/{id}")
    public void deletarTransacao(@PathVariable Long id) {
        transacaoRepository.deleteById(id);
    }

    // Endpoint para obter o saldo total (GET)
    @GetMapping("/saldo")
    public double getSaldoTotal() {
        return relatorioService.calcularSaldoTotal();
    }
}