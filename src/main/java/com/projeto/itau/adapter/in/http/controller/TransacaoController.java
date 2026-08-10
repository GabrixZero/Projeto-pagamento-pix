package com.projeto.itau.adapter.in.http.controller;

import com.projeto.itau.application.port.in.*;
import com.projeto.itau.domain.dto.AtualizarStatusTransacaoRequest;
import com.projeto.itau.domain.dto.CriarTransacaoRequest;
import com.projeto.itau.domain.entity.Transacao;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transacao")
public class TransacaoController {

    private final BuscarTransacaoPorIdUseCase buscarTransacaoPorIdUseCase;
    private final ListarTransacoesUseCase listarTransacoesUseCase;
    private final CriarTransacaoUseCase criarTransacaoUseCase;
    private final AtualizarStatusTransacaoUseCase atualizarStatusTransacaoUseCase;
    private final RemoverTransacaoUseCase removerTransacaoUseCase;

    public TransacaoController(BuscarTransacaoPorIdUseCase buscarTransacaoPorIdUseCase, ListarTransacoesUseCase listarTransacoesUseCase,
                               CriarTransacaoUseCase criarTransacaoUseCase, AtualizarStatusTransacaoUseCase atualizarStatusTransacaoUseCase,
                               RemoverTransacaoUseCase removerTransacaoUseCase) {
        this.buscarTransacaoPorIdUseCase = buscarTransacaoPorIdUseCase;
        this.listarTransacoesUseCase = listarTransacoesUseCase;
        this.criarTransacaoUseCase = criarTransacaoUseCase;
        this.atualizarStatusTransacaoUseCase = atualizarStatusTransacaoUseCase;
        this.removerTransacaoUseCase = removerTransacaoUseCase;
    }

    @GetMapping("/{id_transacao}")
    public ResponseEntity<Transacao> buscarPorTransacaoId(@PathVariable String id_transacao){
        Transacao transacao = buscarTransacaoPorIdUseCase.buscarTransacaoPorId(id_transacao);
        return ResponseEntity.ok(transacao);
    }

    @GetMapping
    public ResponseEntity<List<Transacao>> listarTransacoes(){
        List<Transacao> transacoes = listarTransacoesUseCase.listarTransacoes();
        return ResponseEntity.ok(transacoes);
    }

    @PostMapping
    public ResponseEntity<Transacao> criarTransacao(@Valid @RequestBody CriarTransacaoRequest request){
        Transacao transacao = criarTransacaoUseCase.criarTransacao(request);
        return ResponseEntity.status(201).body(transacao);
    }

    @PatchMapping("/{id_transacao}")
    public ResponseEntity<Transacao> atualizarStatusTransacao(@PathVariable String id_transacao, @Valid @RequestBody AtualizarStatusTransacaoRequest request){
        Transacao transacao = atualizarStatusTransacaoUseCase.atualizarStatusTransacao(id_transacao, request);
        return ResponseEntity.ok(transacao);
    }

    @DeleteMapping("/{id_transacao}")
    public ResponseEntity<Void> removerTransacao(@PathVariable String id_transacao){
        removerTransacaoUseCase.removerTransacao(id_transacao);
        return ResponseEntity.noContent().build();
    }
}
