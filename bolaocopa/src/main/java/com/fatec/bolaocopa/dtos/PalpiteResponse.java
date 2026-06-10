package com.fatec.bolaocopa.dtos;

public record PalpiteResponse (

    Long id,
    String participante,
    String timeA,
    String timeB,
    Integer golsTimeA,
    Integer golsTimeB
){
    
}
