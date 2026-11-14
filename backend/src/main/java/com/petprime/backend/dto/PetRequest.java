package com.petprime.backend.dto;

import com.petprime.backend.enums.Especie;
import com.petprime.backend.enums.Porte;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record PetRequest(
    @NotBlank(message = "O nome do pet e obrigatorio")
    @Size(max = 120)
    String nome,

    @NotNull(message = "A especie e obrigatoria")
    Especie especie,

    @NotBlank(message = "A raca e obrigatoria")
    @Size(max = 100)
    String raca,

    @NotNull(message = "O porte e obrigatorio")
    Porte porte
) {
}
