package com.petprime.backend.dto;

import java.time.LocalTime;

public record HorarioResponse(LocalTime horario, boolean disponivel) {
}
