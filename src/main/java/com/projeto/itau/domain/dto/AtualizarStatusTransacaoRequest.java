package com.projeto.itau.domain.dto;

import jakarta.validation.constraints.NotNull;

public record AtualizarStatusTransacaoRequest(
        @NotNull(message = "Status não pode ser nulo")
        Status status
) {
}
