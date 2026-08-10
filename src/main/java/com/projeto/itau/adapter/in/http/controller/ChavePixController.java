package com.projeto.itau.adapter.in.http.controller;

import com.projeto.itau.application.port.in.*;
import com.projeto.itau.domain.dto.IncluirChavePixRequest;
import com.projeto.itau.domain.dto.AlterarChavePixRequest;
import com.projeto.itau.domain.entity.ChavePix;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chave")
public class ChavePixController {

    private final ConsultarChavePixPorIdUseCase consultarChavePixPorIdUseCase;
    private final ConsultarChavePixUseCase consultarChavePixUseCase;
    private final IncluirChavePixUseCase incluirChavePixUseCase;
    private final AlterarChavePixUseCase alterarChavePixUseCase;
    private final InativarChavePixUseCase inativarChavePixUseCase;

    public ChavePixController(ConsultarChavePixPorIdUseCase consultarChavePixPorIdUseCase,
                              ConsultarChavePixUseCase consultarChavePixUseCase,
                              IncluirChavePixUseCase incluirChavePixUseCase,
                              AlterarChavePixUseCase alterarChavePixUseCase,
                              InativarChavePixUseCase inativarChavePixUseCase) {
        this.consultarChavePixPorIdUseCase = consultarChavePixPorIdUseCase;
        this.consultarChavePixUseCase = consultarChavePixUseCase;
        this.incluirChavePixUseCase = incluirChavePixUseCase;
        this.alterarChavePixUseCase = alterarChavePixUseCase;
        this.inativarChavePixUseCase = inativarChavePixUseCase;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ChavePix> consultarChavePixPorId(@PathVariable String id) {
        ChavePix chavePix = consultarChavePixPorIdUseCase.consultarChavePixPorId(id);
        return ResponseEntity.ok(chavePix);
    }

    @GetMapping
    public ResponseEntity<List<ChavePix>> consultarChavePix() {
        List<ChavePix> chavesPix = consultarChavePixUseCase.consultarChavePix();
        return ResponseEntity.ok(chavesPix);
    }

    @PostMapping
    public ResponseEntity<ChavePix> incluirChavePix(@Valid @RequestBody IncluirChavePixRequest request) {
        ChavePix chavePix = incluirChavePixUseCase.incluirChavePix(request);
        return ResponseEntity.status(201).body(chavePix);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ChavePix> alterarChavePix(@PathVariable String id, @Valid @RequestBody AlterarChavePixRequest request) {
        ChavePix chavePix = alterarChavePixUseCase.alterarChavePix(id, request);
        return ResponseEntity.ok(chavePix);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> inativarChavePix(@PathVariable String id) {
        inativarChavePixUseCase.inativarChavePix(id);
        return ResponseEntity.noContent().build();
    }
}
