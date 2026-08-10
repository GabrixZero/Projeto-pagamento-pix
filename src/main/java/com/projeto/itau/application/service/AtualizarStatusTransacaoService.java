package com.projeto.itau.application.service;

import com.projeto.itau.adapter.out.persistence.TransacaoRepository;
import com.projeto.itau.application.port.in.AtualizarStatusTransacaoUseCase;
import com.projeto.itau.domain.dto.AtualizarStatusTransacaoRequest;
import com.projeto.itau.domain.dto.Status;
import com.projeto.itau.domain.entity.Transacao;
import com.projeto.itau.domain.exception.TransacaoNaoEncontradaException;
import org.springframework.stereotype.Service;

@Service
public class AtualizarStatusTransacaoService implements AtualizarStatusTransacaoUseCase {

    private final TransacaoRepository transacaoRepository;

    public AtualizarStatusTransacaoService(TransacaoRepository transacaoRepository) {
        this.transacaoRepository = transacaoRepository;
    }

    @Override
    public Transacao atualizarStatusTransacao(String id, AtualizarStatusTransacaoRequest request){
        Transacao transacao = transacaoRepository.findById(id)
                .orElseThrow(() -> new TransacaoNaoEncontradaException(id));

        validarTransicaoStatus(transacao.getStatus_Pagamento());

        transacao.setStatus_Pagamento(request.status());
        return transacaoRepository.save(transacao);
    }

    private void validarTransicaoStatus(Status statusAtual) {
        if (statusAtual == Status.PAGO || statusAtual == Status.FALHA_PAGAMENTO) {
            throw new IllegalArgumentException("Não é permitido alterar o status de uma transação " + statusAtual);
        }
    }
}
