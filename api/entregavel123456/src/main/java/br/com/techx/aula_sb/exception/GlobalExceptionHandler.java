package br.com.techx.aula_sb.exception;

import java.time.Instant;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    public record Detalhe(String field, String message) {}
    public record Erro(int status, String error, String message, List<Detalhe> details, Instant timestamp) {}

    private ResponseEntity<Erro> resposta(HttpStatus status, String codigo, String mensagem, List<Detalhe> detalhes) {
        return ResponseEntity.status(status).body(new Erro(status.value(), codigo, mensagem, detalhes, Instant.now()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Erro> validacao(MethodArgumentNotValidException ex) {
        var detalhes = ex.getBindingResult().getFieldErrors().stream()
                .map(erro -> new Detalhe(erro.getField(), erro.getDefaultMessage())).toList();
        return resposta(HttpStatus.BAD_REQUEST, "VALIDATION_ERROR", "Os dados fornecidos são inválidos.", detalhes);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Erro> jsonInvalido() {
        return resposta(HttpStatus.BAD_REQUEST, "INVALID_JSON", "O corpo da requisição é inválido.", List.of());
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Erro> parametroInvalido() {
        return resposta(HttpStatus.BAD_REQUEST, "INVALID_PARAMETER", "O parâmetro informado é inválido.", List.of());
    }

    @ExceptionHandler(ParametroInvalidoException.class)
    public ResponseEntity<Erro> parametroInvalido(ParametroInvalidoException ex) {
        return resposta(HttpStatus.BAD_REQUEST, "INVALID_PARAMETER", ex.getMessage(), List.of());
    }

    @ExceptionHandler(RegraNegocioException.class)
    public ResponseEntity<Erro> regraNegocio(RegraNegocioException ex) {
        return resposta(HttpStatus.UNPROCESSABLE_ENTITY, "BUSINESS_ERROR", ex.getMessage(), List.of());
    }

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<Erro> recursoNaoEncontrado(RecursoNaoEncontradoException ex) {
        return resposta(HttpStatus.NOT_FOUND, "NOT_FOUND", ex.getMessage(), List.of());
    }

    @ExceptionHandler({NoHandlerFoundException.class, NoResourceFoundException.class})
    public ResponseEntity<Erro> rotaNaoEncontrada() {
        return resposta(HttpStatus.NOT_FOUND, "NOT_FOUND", "Rota não encontrada.", List.of());
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<Erro> metodoNaoPermitido() {
        return resposta(HttpStatus.METHOD_NOT_ALLOWED, "METHOD_NOT_ALLOWED", "Método não permitido para esta rota.", List.of());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Erro> erroInterno(Exception ex) {
        log.error("Erro interno ao processar requisição", ex);
        return resposta(HttpStatus.INTERNAL_SERVER_ERROR, "INTERNAL_ERROR", "Erro interno no servidor. Tente novamente mais tarde.", List.of());
    }
}
