package com.petprime.backend.validation;

import com.petprime.backend.dto.AgendamentoRequest;
import com.petprime.backend.exception.HorarioIndisponivelException;
import com.petprime.backend.repository.AgendamentoRepository;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(3)
public class RegraDisponibilidade extends RegraBaseAgendamento {

    private final AgendamentoRepository repository;

    public RegraDisponibilidade(AgendamentoRepository repository) {
        this.repository = repository;
    }

    @Override
    public void validar(AgendamentoRequest requisicao) {
        if (repository.existsByDataAndHorario(requisicao.data(), requisicao.horario())) {
            throw new HorarioIndisponivelException("Horario ja preenchido. Escolha outro horario");
        }
    }
}
