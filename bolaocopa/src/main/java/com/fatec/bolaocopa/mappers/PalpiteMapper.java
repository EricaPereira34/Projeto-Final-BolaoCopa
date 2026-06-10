package com.fatec.bolaocopa.mappers;

import com.fatec.bolaocopa.dtos.PalpiteRequest;
import com.fatec.bolaocopa.dtos.PalpiteResponse;
import com.fatec.bolaocopa.entities.Palpite;

public class PalpiteMapper {

    public static Palpite toEntity(PalpiteRequest request) {
        Palpite p = new Palpite();

        p.setParticipante(request.participante());
        p.setTimeA(request.timeA());
        p.setTimeB(request.timeB());
        p.setGolsTimeA(request.golsTimeA());
        p.setGolsTimeB(request.golsTimeB());

        return p;   
    }
    
    public static PalpiteResponse toDTO(Palpite palpite) {
        return new PalpiteResponse(

            palpite.getId(),
            palpite.getParticipante(),
            palpite.getTimeA(),
            palpite.getTimeB(),
            palpite.getGolsTimeA(),
            palpite.getGolsTimeB()
        );
    }
}
