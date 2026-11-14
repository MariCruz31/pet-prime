package com.petprime.backend.validation;

import com.petprime.backend.dto.AgendamentoRequest;
import java.time.LocalDate;
import java.time.LocalTime;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(2)
public class RegraHorario extends RegraBaseAgendamento {

    @Override
    public void validar(AgendamentoRequest requisicao) {
        LocalTime horario = requisicao.horario();

        exigir(PoliticaAgendamento.HORARIOS.contains(horario),
            "Horario invalido: escolha 08, 09, 10, 11, 13, 14, 15 ou 16 horas");

        LocalDate hoje = LocalDate.now(PoliticaAgendamento.FUSO);
        if (requisicao.data().equals(hoje)) {
            exigir(horario.isAfter(LocalTime.now(PoliticaAgendamento.FUSO)),
                "Nao e permitido agendar em horarios que ja passaram");
        }
    }
}
