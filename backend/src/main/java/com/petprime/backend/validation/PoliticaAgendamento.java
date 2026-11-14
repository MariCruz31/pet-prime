package com.petprime.backend.validation;

import java.time.LocalTime;
import java.time.ZoneId;
import java.util.List;

/** Configuracao unica dos horarios aceitos pelo Pet Prime. */
public final class PoliticaAgendamento {

    public static final ZoneId FUSO = ZoneId.of("America/Recife");

    public static final List<LocalTime> HORARIOS = List.of(
        LocalTime.of(8, 0),
        LocalTime.of(9, 0),
        LocalTime.of(10, 0),
        LocalTime.of(11, 0),
        LocalTime.of(13, 0),
        LocalTime.of(14, 0),
        LocalTime.of(15, 0),
        LocalTime.of(16, 0)
    );

    private PoliticaAgendamento() {
    }
}
