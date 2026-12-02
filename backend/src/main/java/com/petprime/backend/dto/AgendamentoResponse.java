
package com.petprime.backend.dto;

import com.petprime.backend.enums.Cortesia;
import com.petprime.backend.enums.TipoServico;
import java.time.LocalDate;
import java.time.LocalTime;

public record AgendamentoResponse(
    Long id,
    String nomeTutor,
    String nomePet,
    TipoServico servico,
    Cortesia cortesia,
    LocalDate data,
    LocalTime horario,
    String observacoes,
    String mensagem
) {

    public AgendamentoResponse(
        Long id,
        String nomeTutor,
        String nomePet,
        TipoServico servico,
        Cortesia cortesia,
        LocalDate data,
        LocalTime horario,
        String mensagem
    ) {
        this(
            id,
            nomeTutor,
            nomePet,
            servico,
            cortesia,
            data,
            horario,
            null,
            mensagem
        );
    }

    public AgendamentoResponse(
        Long id,
        String nomeTutor,
        String nomePet,
        TipoServico servico,
        LocalDate data,
        LocalTime horario,
        String mensagem
    ) {
        this(
            id,
            nomeTutor,
            nomePet,
            servico,
            Cortesia.NENHUMA,
            data,
            horario,
            null,
            mensagem
        );
    }
}
