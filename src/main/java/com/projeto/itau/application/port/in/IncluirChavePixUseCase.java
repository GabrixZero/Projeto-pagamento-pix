package com.projeto.itau.application.port.in;

import com.projeto.itau.domain.dto.IncluirChavePixRequest;
import com.projeto.itau.domain.entity.ChavePix;

public interface IncluirChavePixUseCase {
    ChavePix incluirChavePix(IncluirChavePixRequest request);
}
