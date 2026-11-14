package com.petprime.backend.dto;

import java.time.LocalDate;
import java.util.List;

public record HorariosDisponiveisResponse(LocalDate data, List<HorarioResponse> horarios) {
}
