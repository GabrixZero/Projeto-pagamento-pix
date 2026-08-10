package com.projeto.itau.adapter.in.http.controller;

import com.projeto.itau.application.port.in.AlterarChavePixUseCase;
import com.projeto.itau.application.port.in.ConsultarChavePixPorIdUseCase;
import com.projeto.itau.application.port.in.ConsultarChavePixUseCase;
import com.projeto.itau.application.port.in.IncluirChavePixUseCase;
import com.projeto.itau.application.port.in.InativarChavePixUseCase;
import com.projeto.itau.domain.dto.AlterarChavePixRequest;
import com.projeto.itau.domain.dto.IncluirChavePixRequest;
import com.projeto.itau.domain.dto.TipoChave;
import com.projeto.itau.domain.dto.TipoConta;
import com.projeto.itau.domain.entity.ChavePix;
import com.projeto.itau.domain.exception.ChaveInativaException;
import com.projeto.itau.domain.exception.ChavePixNaoEncontradaException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ChavePixController.class)
@DisplayName("ChavePixController Tests")
class ChavePixControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ConsultarChavePixPorIdUseCase consultarChavePixPorIdUseCase;

    @MockitoBean
    private ConsultarChavePixUseCase consultarChavePixUseCase;

    @MockitoBean
    private IncluirChavePixUseCase incluirChavePixUseCase;

    @MockitoBean
    private AlterarChavePixUseCase alterarChavePixUseCase;

    @MockitoBean
    private InativarChavePixUseCase inativarChavePixUseCase;

    @Autowired
    private ObjectMapper objectMapper;

    private String chaveId;
    private ChavePix chavePix;
    private IncluirChavePixRequest incluirRequest;
    private AlterarChavePixRequest alterarRequest;

    @BeforeEach
    void setUp() {
        chaveId = "550e8400-e29b-41d4-a716-446655440000";
        chavePix = ChavePix.builder()
                .id(chaveId)
                .tipo_chave(TipoChave.CPF)
                .valor_chave("12345678901")
                .tipo_conta(TipoConta.CORRENTE)
                .numero_agencia(1234)
                .numero_conta(56789012)
                .nome_correntista("João")
                .sobrenome_correntista("Silva")
                .data_hora_inclusao(LocalDateTime.now())
                .build();

        incluirRequest = new IncluirChavePixRequest(
                TipoChave.CPF,
                "12345678901",
                TipoConta.CORRENTE,
                1234,
                56789012,
                "João",
                "Silva"
        );

        alterarRequest = new AlterarChavePixRequest(
                TipoConta.POUPANCA,
                9999,
                11122233,
                "João Alterado",
                "Silva Alterado"
        );
    }

    @Test
    @DisplayName("GET /chave/{id} deve retornar 200 com chave PIX válida")
    void getConsultarChavePixPorIdComSucesso() throws Exception {
        when(consultarChavePixPorIdUseCase.consultarChavePixPorId(chaveId))
                .thenReturn(chavePix);

        mockMvc.perform(get("/chave/{id}", chaveId)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(chaveId))
                .andExpect(jsonPath("$.nome_correntista").value("João"))
                .andExpect(jsonPath("$.tipo_chave").value("CPF"));

        verify(consultarChavePixPorIdUseCase).consultarChavePixPorId(chaveId);
    }

    @Test
    @DisplayName("GET /chave/{id} deve retornar 404 quando não encontrada")
    void getConsultarChavePixPorIdNaoEncontrada() throws Exception {
        when(consultarChavePixPorIdUseCase.consultarChavePixPorId(chaveId))
                .thenThrow(new ChavePixNaoEncontradaException(chaveId));

        mockMvc.perform(get("/chave/{id}", chaveId)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.titulo").value("Chave PIX não encontrada"))
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    @DisplayName("GET /chave deve retornar 200 com lista de chaves PIX")
    void getConsultarChavePixComSucesso() throws Exception {
        ChavePix chavePix2 = ChavePix.builder()
                .id("550e8400-e29b-41d4-a716-446655440001")
                .tipo_chave(TipoChave.EMAIL)
                .valor_chave("maria@example.com")
                .tipo_conta(TipoConta.POUPANCA)
                .numero_agencia(5678)
                .numero_conta(87654321)
                .nome_correntista("Maria")
                .sobrenome_correntista("Santos")
                .data_hora_inclusao(LocalDateTime.now())
                .build();

        List<ChavePix> chaves = Arrays.asList(chavePix, chavePix2);
        when(consultarChavePixUseCase.consultarChavePix()).thenReturn(chaves);

        mockMvc.perform(get("/chave")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nome_correntista").value("João"))
                .andExpect(jsonPath("$[1].nome_correntista").value("Maria"));

        verify(consultarChavePixUseCase).consultarChavePix();
    }

    @Test
    @DisplayName("GET /chave deve retornar 200 com lista vazia")
    void getConsultarChavePixVazia() throws Exception {
        when(consultarChavePixUseCase.consultarChavePix())
                .thenReturn(Collections.emptyList());

        mockMvc.perform(get("/chave")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());

        verify(consultarChavePixUseCase).consultarChavePix();
    }

    @Test
    @DisplayName("POST /chave deve retornar 201 com chave PIX criada")
    void postIncluirChavePixComSucesso() throws Exception {
        when(incluirChavePixUseCase.incluirChavePix(any(IncluirChavePixRequest.class)))
                .thenReturn(chavePix);

        mockMvc.perform(post("/chave")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(incluirRequest)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(chaveId))
                .andExpect(jsonPath("$.nome_correntista").value("João"));

        verify(incluirChavePixUseCase).incluirChavePix(any(IncluirChavePixRequest.class));
    }

    @Test
    @DisplayName("POST /chave deve retornar 422 com validação falha")
    void postIncluirChavePixValidacaoFalha() throws Exception {
        IncluirChavePixRequest requestInvalido = new IncluirChavePixRequest(
                null,
                "",
                TipoConta.CORRENTE,
                1234,
                56789012,
                "João",
                "Silva"
        );

        mockMvc.perform(post("/chave")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestInvalido)))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(jsonPath("$.titulo").value("Validação falhou"))
                .andExpect(jsonPath("$.status").value(422));
    }

    @Test
    @DisplayName("PATCH /chave/{id} deve retornar 200 com chave PIX alterada")
    void patchAlterarChavePixComSucesso() throws Exception {
        chavePix.setTipo_conta(TipoConta.POUPANCA);
        chavePix.setNome_correntista("João Alterado");
        when(alterarChavePixUseCase.alterarChavePix(anyString(), any(AlterarChavePixRequest.class)))
                .thenReturn(chavePix);

        mockMvc.perform(patch("/chave/{id}", chaveId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(alterarRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.tipo_conta").value("POUPANCA"))
                .andExpect(jsonPath("$.nome_correntista").value("João Alterado"));

        verify(alterarChavePixUseCase).alterarChavePix(anyString(), any(AlterarChavePixRequest.class));
    }

    @Test
    @DisplayName("PATCH /chave/{id} deve retornar 404 quando não encontrada")
    void patchAlterarChavePixNaoEncontrada() throws Exception {
        when(alterarChavePixUseCase.alterarChavePix(anyString(), any(AlterarChavePixRequest.class)))
                .thenThrow(new ChavePixNaoEncontradaException(chaveId));

        mockMvc.perform(patch("/chave/{id}", chaveId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(alterarRequest)))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.titulo").value("Chave PIX não encontrada"));
    }

    @Test
    @DisplayName("PATCH /chave/{id} deve retornar 422 quando chave está inativa")
    void patchAlterarChavePixInativa() throws Exception {
        when(alterarChavePixUseCase.alterarChavePix(anyString(), any(AlterarChavePixRequest.class)))
                .thenThrow(new ChaveInativaException(chaveId));

        mockMvc.perform(patch("/chave/{id}", chaveId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(alterarRequest)))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(jsonPath("$.titulo").value("Chave PIX inativa"))
                .andExpect(jsonPath("$.status").value(422));
    }

    @Test
    @DisplayName("DELETE /chave/{id} deve retornar 204")
    void deleteInativarChavePixComSucesso() throws Exception {
        doNothing().when(inativarChavePixUseCase).inativarChavePix(chaveId);

        mockMvc.perform(delete("/chave/{id}", chaveId)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent());

        verify(inativarChavePixUseCase).inativarChavePix(chaveId);
    }

    @Test
    @DisplayName("DELETE /chave/{id} deve retornar 404 quando não encontrada")
    void deleteInativarChavePixNaoEncontrada() throws Exception {
        doThrow(new ChavePixNaoEncontradaException(chaveId))
                .when(inativarChavePixUseCase).inativarChavePix(chaveId);

        mockMvc.perform(delete("/chave/{id}", chaveId)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.titulo").value("Chave PIX não encontrada"));
    }

    @Test
    @DisplayName("DELETE /chave/{id} deve retornar 422 quando chave já inativa")
    void deleteInativarChavePixJaInativa() throws Exception {
        doThrow(new ChaveInativaException(chaveId))
                .when(inativarChavePixUseCase).inativarChavePix(chaveId);

        mockMvc.perform(delete("/chave/{id}", chaveId)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(jsonPath("$.titulo").value("Chave PIX inativa"))
                .andExpect(jsonPath("$.status").value(422));
    }
}
