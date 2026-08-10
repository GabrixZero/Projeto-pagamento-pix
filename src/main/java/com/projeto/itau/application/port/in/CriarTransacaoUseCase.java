package com.projeto.itau.application.port.in;

import com.projeto.itau.domain.dto.CriarTransacaoRequest;
import com.projeto.itau.domain.entity.Transacao;

public interface CriarTransacaoUseCase {
    Transacao criarTransacao(CriarTransacaoRequest request);
}
