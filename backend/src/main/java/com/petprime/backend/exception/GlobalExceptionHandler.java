package com.petprime.backend.exception;

import com.petprime.backend.dto.ErroResponse;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(HorarioIndisponivelException.class)
    public ResponseEntity<ErroResponse> tratarHorarioOcupado(HorarioIndisponivelException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
            .body(new ErroResponse(ex.getMessage(), Map.of()));
    }

    @ExceptionHandler(RegraNegocioException.class)
    public ResponseEntity<ErroResponse> tratarRegra(RegraNegocioException ex) {
        return ResponseEntity.badRequest()
            .body(new ErroResponse(ex.getMessage(), Map.of()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResponse> tratarValidacao(MethodArgumentNotValidException ex) {
        Map<String, String> campos = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(erro ->
            campos.putIfAbsent(erro.getField(), erro.getDefaultMessage())
        );
        return ResponseEntity.badRequest()
            .body(new ErroResponse("Verifique os campos informados", campos));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErroResponse> tratarJson(HttpMessageNotReadableException ex) {
        return ResponseEntity.badRequest().body(new ErroResponse(
            "Dados invalidos: verifique especie, porte, servico, data e horario", Map.of()));
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErroResponse> tratarParametro(MethodArgumentTypeMismatchException ex) {
        return ResponseEntity.badRequest().body(new ErroResponse(
            "Parametro invalido: use a data no formato AAAA-MM-DD", Map.of()));
    }
}
