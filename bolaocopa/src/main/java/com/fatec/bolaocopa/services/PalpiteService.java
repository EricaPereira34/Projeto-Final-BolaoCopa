package com.fatec.bolaocopa.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fatec.bolaocopa.dtos.PalpiteRequest;
import com.fatec.bolaocopa.dtos.PalpiteResponse;
import com.fatec.bolaocopa.entities.Palpite;
import com.fatec.bolaocopa.mappers.PalpiteMapper;
import com.fatec.bolaocopa.repositories.PalpiteRepository;

@Service
public class PalpiteService {

    @Autowired
    private PalpiteRepository repository;

    public List<PalpiteResponse> findAll() {
        return repository.findAll()
                .stream()
                .map(PalpiteMapper::toDTO)
                .toList();
    }

    public PalpiteResponse findById(Long id) {
        Palpite palpite = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Palpite não encontrado"));

        return PalpiteMapper.toDTO(palpite);
    }

    public PalpiteResponse save(PalpiteRequest request) {
        Palpite palpite = PalpiteMapper.toEntity(request);
        palpite = repository.save(palpite);

        return PalpiteMapper.toDTO(palpite);
    }

    public void update(PalpiteRequest request, Long id) {
        Palpite palpite = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Palpite não encontrado"));

        palpite.setParticipante(request.participante());
        palpite.setTimeA(request.timeA());
        palpite.setTimeB(request.timeB());
        palpite.setGolsTimeA(request.golsTimeA());
        palpite.setGolsTimeB(request.golsTimeB());

        repository.save(palpite);
    }

    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Palpite não encontrado");
        }

        repository.deleteById(id);
    }
}