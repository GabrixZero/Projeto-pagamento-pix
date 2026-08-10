package com.projeto.itau.domain.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class IncluirChavePixRequest {

    @NotNull(message = "Tipo de chave é obrigatório")
    private TipoChave tipo_chave;

    @NotBlank(message = "Valor da chave é obrigatório")
    @Size(max = 77, message = "Valor da chave não pode exceder 77 caracteres")
    private String valor_chave;

    @NotNull(message = "Tipo de conta é obrigatório")
    private TipoConta tipo_conta;

    @NotNull(message = "Número de agência é obrigatório")
    private Integer numero_agencia;

    @NotNull(message = "Número de conta é obrigatório")
    private Integer numero_conta;

    @NotBlank(message = "Nome do correntista é obrigatório")
    @Size(max = 30, message = "Nome do correntista não pode exceder 30 caracteres")
    private String nome_correntista;

    @Size(max = 45, message = "Sobrenome do correntista não pode exceder 45 caracteres")
    private String sobrenome_correntista;
}
