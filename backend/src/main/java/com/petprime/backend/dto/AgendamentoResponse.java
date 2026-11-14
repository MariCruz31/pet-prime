package com.petprime.backend.dto;

import com.petprime.backend.enums.TipoServico;
import java.time.LocalDate;
import java.time.LocalTime;

public record AgendamentoResponse(
    Long id,
    String nomeTutor,
    String nomePet,
    TipoServico servico,
    LocalDate data,
    LocalTime horario,
    String mensagem
) {
}
