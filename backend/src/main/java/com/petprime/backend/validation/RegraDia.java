package com.petprime.backend.validation;

import com.petprime.backend.dto.AgendamentoRequest;
import java.time.DayOfWeek;
import java.time.LocalDate;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class RegraDia extends RegraBaseAgendamento {

    @Override
    public void validar(AgendamentoRequest requisicao) {
        LocalDate data = requisicao.data();
        LocalDate hoje = LocalDate.now(PoliticaAgendamento.FUSO);

        exigir(!data.isBefore(hoje), "Nao e permitido agendar em datas passadas");
        exigir(data.getDayOfWeek() != DayOfWeek.SUNDAY, "Nao ha atendimento aos domingos");
    }
}
