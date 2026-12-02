
package com.petprime.backend.dto;

import com.petprime.backend.enums.Cortesia;
import com.petprime.backend.enums.TipoServico;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalTime;

public record AgendamentoRequest(
    @NotNull(message = "Informe os dados do tutor") @Valid TutorRequest tutor,
    @NotNull(message = "Informe os dados do pet") @Valid PetRequest pet,
    @NotNull(message = "O servico e obrigatorio") TipoServico servico,
    Cortesia cortesia,
    @NotNull(message = "A data e obrigatoria") LocalDate data,
    @NotNull(message = "O horario e obrigatorio") LocalTime horario,

    @Size(
        max = 300,
        message = "As observacoes devem ter no maximo 300 caracteres"
    )
    String observacoes
) {
}
