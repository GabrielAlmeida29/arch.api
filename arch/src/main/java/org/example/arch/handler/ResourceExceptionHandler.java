package org.example.arch.handler;

import jakarta.servlet.http.HttpServletRequest;

import org.example.arch.handler.exceptions.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.OffsetDateTime;
import java.util.List;

@ControllerAdvice
public class ResourceExceptionHandler {

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Error> httpMessage(
            HttpMessageNotReadableException ex, WebRequest request) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        Error error = new Error();
        error.setStatus(status.value());
        error.setTitle("Bad Request");
        error.setTimestamp(OffsetDateTime.now());
        error.setDetail(ex.getClass() + " " + ex.getMessage());
        error.setUserMessage("Requisicao Mal Formatada");
        return ResponseEntity.status(status).body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Error> validationException(
            MethodArgumentNotValidException ex, HttpServletRequest request) {
        HttpStatus status = HttpStatus.UNPROCESSABLE_ENTITY;

        List<Error.ValidationError> validationErrors =
                ex.getBindingResult().getAllErrors().stream()
                        .map(
                                objectError -> {
                                    String message = objectError.getDefaultMessage();
                                    String name = ((FieldError) objectError).getField();

                                    Error.ValidationError validationError =
                                            new Error.ValidationError();
                                    validationError.setName(name);
                                    validationError.setUserMessage(message);
                                    return validationError;
                                })
                        .toList();

        Error error = new Error();
        error.setStatus(status.value());
        error.setTitle("Erro validacao");
        error.setTimestamp(OffsetDateTime.now());
        error.setDetail(ex.getMessage());
        error.setUserMessage("Erro em campo de validacao");
        error.setValidationErrors(validationErrors);

        return ResponseEntity.status(status).body(error);
    }

    @ExceptionHandler(ContratoInexistenteException.class)
    public ResponseEntity<Error> contratoInexistente(ContratoInexistenteException ex) {
        return notFound(ex, "Contrato não encontrado");
    }

    @ExceptionHandler(LojaInexistenteException.class)
    public ResponseEntity<Error> lojaInexistente(LojaInexistenteException ex) {
        return notFound(ex, "Loja não encontrada");
    }

    @ExceptionHandler(EspecificadorInexistenteException.class)
    public ResponseEntity<Error> especificadorInexistente(EspecificadorInexistenteException ex) {
        return notFound(ex, "Especificador não encontrado");
    }

    @ExceptionHandler(GerenteInexistenteException.class)
    public ResponseEntity<Error> gerenteInexistente(GerenteInexistenteException ex) {
        return notFound(ex, "Gerente não encontrado");
    }

    @ExceptionHandler(AdminInexistenteException.class)
    public ResponseEntity<Error> adminInexistente(AdminInexistenteException ex) {
        return notFound(ex, "Admin não encontrado");
    }

    @ExceptionHandler(EnderecoInexistenteException.class)
    public ResponseEntity<Error> enderecoInexistente(EnderecoInexistenteException ex) {
        return notFound(ex, "Endereço não encontrado");
    }

    @ExceptionHandler(PontoInexistenteException.class)
    public ResponseEntity<Error> pontoInexistente(PontoInexistenteException ex) {
        return notFound(ex, "Ponto não encontrado");
    }

    @ExceptionHandler(UsuarioInexistenteException.class)
    public ResponseEntity<Error> usuarioInexistente(UsuarioInexistenteException ex) {
        return notFound(ex, "Usuário não encontrado");
    }

    private ResponseEntity<Error> notFound(RuntimeException ex, String userMessage) {
        HttpStatus status = HttpStatus.NOT_FOUND;
        Error error = new Error();
        error.setStatus(status.value());
        error.setTitle("Not Found");
        error.setTimestamp(OffsetDateTime.now());
        error.setDetail(ex.getClass() + " " + userMessage);
        error.setUserMessage(userMessage);
        return ResponseEntity.status(status).body(error);
    }
}
