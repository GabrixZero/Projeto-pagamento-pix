package com.projeto.itau.adapter.in.http.handler;

import com.projeto.itau.domain.exception.ChaveDuplicadaException;
import com.projeto.itau.domain.exception.ChaveInativaException;
import com.projeto.itau.domain.exception.ChavePixNaoEncontradaException;
import com.projeto.itau.domain.exception.LimiteChavesExcedidoException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ChavePixNaoEncontradaException.class)
    public ResponseEntity<ErrorResponse> handleChavePixNaoEncontrada(ChavePixNaoEncontradaException e){
        ErrorResponse error = new ErrorResponse(
                "Chave PIX não encontrada",
                e.getMessage(),
                404
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(ChaveDuplicadaException.class)
    public ResponseEntity<ErrorResponse> handleChaveDuplicada(ChaveDuplicadaException e){
        ErrorResponse error = new ErrorResponse(
                "Chave PIX duplicada",
                e.getMessage(),
                422
        );
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(error);
    }

    @ExceptionHandler(LimiteChavesExcedidoException.class)
    public ResponseEntity<ErrorResponse> handleLimiteChavesExcedido(LimiteChavesExcedidoException e){
        ErrorResponse error = new ErrorResponse(
                "Limite de chaves excedido",
                e.getMessage(),
                422
        );
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(error);
    }

    @ExceptionHandler(ChaveInativaException.class)
    public ResponseEntity<ErrorResponse> handleChaveInativa(ChaveInativaException e){
        ErrorResponse error = new ErrorResponse(
                "Chave PIX inativa",
                e.getMessage(),
                422
        );
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(error);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgumentException(IllegalArgumentException e){
        ErrorResponse error = new ErrorResponse(
                "Validação de argumento falhou",
                e.getMessage(),
                422
        );
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleMethodArgumentNotValid(MethodArgumentNotValidException e){
        String mensagem = e.getBindingResult().getAllErrors().get(0).getDefaultMessage();
        ErrorResponse error = new ErrorResponse(
                "Validação falhou",
                mensagem,
                422
        );
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(error);
    }
}
