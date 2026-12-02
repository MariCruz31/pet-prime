package com.petprime.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record TutorRequest(

    @NotBlank(message = "O nome do tutor e obrigatorio")
    @Size(
        min = 3,
        max = 100,
        message = "O nome deve ter entre 3 e 100 caracteres"
    )
    @Pattern(
        regexp = "^[\\p{L}]+(?:[ '-][\\p{L}]+)*$",
        message = "O nome deve conter apenas letras e separadores de nome"
    )
    String nome,

    @NotBlank(message = "O WhatsApp e obrigatorio")
    @Pattern(
        regexp = "^[0-9]{10,11}$",
        message = "Informe o WhatsApp com DDD e apenas numeros"
    )
    String whatsapp

) {
}