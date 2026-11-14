package com.petprime.backend.service;

import com.petprime.backend.dto.PetRequest;
import com.petprime.backend.entity.Pet;
import com.petprime.backend.entity.Tutor;
import com.petprime.backend.repository.PetRepository;
import org.springframework.stereotype.Service;

@Service
public class PetService {

    private final PetRepository repository;

    public PetService(PetRepository repository) {
        this.repository = repository;
    }

    public Pet cadastrar(PetRequest request, Tutor tutor) {
        Pet pet = new Pet(request.nome().trim(), request.especie(),
            request.raca().trim(), request.porte(), tutor);
        return repository.save(pet);
    }
}
