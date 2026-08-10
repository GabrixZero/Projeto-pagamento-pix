package com.projeto.itau.application.service;

import com.projeto.itau.adapter.out.persistence.ChavePixRepository;
import com.projeto.itau.domain.dto.TipoChave;
import com.projeto.itau.domain.dto.TipoConta;
import com.projeto.itau.domain.entity.ChavePix;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("ConsultarChavePixService Tests")
class ConsultarChavePixServiceTest {

    @Mock
    private ChavePixRepository chavePixRepository;

    @InjectMocks
    private ConsultarChavePixService consultarChavePixService;

    private ChavePix chavePix1;
    private ChavePix chavePix2;

    @BeforeEach
    void setUp() {
        chavePix1 = ChavePix.builder()
                .id("550e8400-e29b-41d4-a716-446655440001")
                .tipo_chave(TipoChave.CPF)
                .valor_chave("12345678901")
                .tipo_conta(TipoConta.CORRENTE)
                .numero_agencia(1234)
                .numero_conta(56789012)
                .nome_correntista("João")
                .sobrenome_correntista("Silva")
                .data_hora_inclusao(LocalDateTime.now())
                .build();

        chavePix2 = ChavePix.builder()
                .id("550e8400-e29b-41d4-a716-446655440002")
                .tipo_chave(TipoChave.EMAIL)
                .valor_chave("maria@example.com")
                .tipo_conta(TipoConta.POUPANCA)
                .numero_agencia(5678)
                .numero_conta(87654321)
                .nome_correntista("Maria")
                .sobrenome_correntista("Santos")
                .data_hora_inclusao(LocalDateTime.now())
                .build();
    }

    @Test
    @DisplayName("Deve consultar todas as chaves PIX com sucesso")
    void deveConsultarTodasAsChavesPixComSucesso() {
        when(chavePixRepository.findAll()).thenReturn(Arrays.asList(chavePix1, chavePix2));

        List<ChavePix> resultado = consultarChavePixService.consultarChavePix();

        assertThat(resultado)
                .isNotEmpty()
                .hasSize(2)
                .containsExactlyInAnyOrder(chavePix1, chavePix2);

        verify(chavePixRepository).findAll();
    }

    @Test
    @DisplayName("Deve retornar lista vazia quando nenhuma chave existe")
    void deveRetornarListaVaziaQuandoNenhumaChaveExiste() {
        when(chavePixRepository.findAll()).thenReturn(Collections.emptyList());

        List<ChavePix> resultado = consultarChavePixService.consultarChavePix();

        assertThat(resultado)
                .isNotNull()
                .isEmpty();

        verify(chavePixRepository).findAll();
    }

    @Test
    @DisplayName("Deve retornar chaves PIX com tipos de chave diferentes")
    void deveRetornarChavesPixComTiposDeChaveDiferentes() {
        when(chavePixRepository.findAll()).thenReturn(Arrays.asList(chavePix1, chavePix2));

        List<ChavePix> resultado = consultarChavePixService.consultarChavePix();

        assertThat(resultado)
                .extracting(ChavePix::getTipo_chave)
                .containsExactlyInAnyOrder(TipoChave.CPF, TipoChave.EMAIL);
    }
}
