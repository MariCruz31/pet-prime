package com.petprime.backend.validation;

import com.petprime.backend.exception.RegraNegocioException;

/** Classe abstrata com comportamento compartilhado entre regras de negocio. */
public abstract class RegraBaseAgendamento implements RegraAgendamento {

    protected final void exigir(boolean condicao, String mensagem) {
        if (!condicao) {
            throw new RegraNegocioException(mensagem);
        }
    }
}
