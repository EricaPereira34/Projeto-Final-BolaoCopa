package com.fatec.bolaocopa.controller;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.fatec.bolaocopa.dtos.PalpiteRequest;
import com.fatec.bolaocopa.dtos.PalpiteResponse;
import com.fatec.bolaocopa.services.PalpiteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/palpites")
@CrossOrigin
public class PalpiteController {

    @Autowired
    private PalpiteService service;

    @GetMapping
    public ResponseEntity<List<PalpiteResponse>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("{id}")
    public ResponseEntity<PalpiteResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));  
    }
    
    @PostMapping
    public ResponseEntity<PalpiteResponse> save(@Valid @RequestBody PalpiteRequest palpite) {
        PalpiteResponse p = service.save(palpite);

        URI location = ServletUriComponentsBuilder
                    .fromCurrentRequest()
                    .path("/{id}")
                    .buildAndExpand(p.id())
                    .toUri();

        return ResponseEntity.created(location).body(p);            
    }
    
     @PutMapping("{id}")
    public ResponseEntity<Void> update(@PathVariable Long id,
                                       @Valid @RequestBody PalpiteRequest palpite) {
        service.update(palpite, id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

