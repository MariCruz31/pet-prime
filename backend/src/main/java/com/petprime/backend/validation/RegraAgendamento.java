package com.petprime.backend.validation;

import com.petprime.backend.dto.AgendamentoRequest;

/** Contrato compartilhado pelas validacoes do agendamento. */
public interface RegraAgendamento {
    void validar(AgendamentoRequest requisicao);
}
