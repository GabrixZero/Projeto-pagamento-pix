package com.projeto.itau.application.port.in;

import com.projeto.itau.domain.dto.AlterarChavePixRequest;
import com.projeto.itau.domain.entity.ChavePix;

public interface AlterarChavePixUseCase {
    ChavePix alterarChavePix(String id, AlterarChavePixRequest request);
}
