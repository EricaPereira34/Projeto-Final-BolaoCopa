package com.fatec.bolaocopa.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PalpiteRequest(

    @NotBlank(message = "Participante é obrigatório")
    String participante,

    @NotBlank(message = "Time A é obrigatório")
    String timeA,

    @NotBlank(message = "Time B é obrigatório")
    String timeB,

    @NotNull(message = "Gols do Time A é obrigatório")
    Integer golsTimeA,

    @NotNull(message = "Gols do Time B é obrigatório")
    Integer golsTimeB

) {
}