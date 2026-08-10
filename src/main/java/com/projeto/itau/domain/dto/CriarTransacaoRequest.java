package com.projeto.itau.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CriarTransacaoRequest(
        @NotNull(message = "Tipo de chave não pode ser nulo")
        Chave tipo_Chave,

        @NotBlank(message = "Valor da chave não pode estar vazio")
        String valor_Chave,

        @NotNull(message = "Tipo de conta não pode ser nulo")
        Conta tipo_Conta,

        @NotBlank(message = "Número da agência não pode ser nulo")
        String numero_Agencia,

        @NotBlank(message = "Número da conta não pode ser nulo")
        String numero_Conta,

        @NotBlank(message = "Nome do titular não pode estar vazio")
        String nome_Titular,

        @NotBlank(message = "Valor do pagamento não pode estar vazio")
        String valor_Pagamento
) {
}
