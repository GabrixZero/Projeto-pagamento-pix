package com.projeto.itau.domain.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.projeto.itau.domain.dto.TipoChave;
import com.projeto.itau.domain.dto.TipoConta;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDateTime;

@Entity
@Table(name = "chave_pix")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChavePix {

    @Id
    @UuidGenerator
    private String id;

    private TipoChave tipo_chave;
    private String valor_chave;
    private TipoConta tipo_conta;
    private Integer numero_agencia;
    private Integer numero_conta;
    private String nome_correntista;
    private String sobrenome_correntista;

    @JsonFormat(pattern = "dd/MM/yyyy HH:mm:ss", timezone = "America/Sao_Paulo")
    private LocalDateTime data_hora_inclusao;

    @JsonFormat(pattern = "dd/MM/yyyy HH:mm:ss", timezone = "America/Sao_Paulo")
    private LocalDateTime data_hora_inativacao;
}
