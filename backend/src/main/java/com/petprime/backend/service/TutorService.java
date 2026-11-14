package com.petprime.backend.service;

import com.petprime.backend.dto.TutorRequest;
import com.petprime.backend.entity.Tutor;
import com.petprime.backend.repository.TutorRepository;
import org.springframework.stereotype.Service;

@Service
public class TutorService {

    private final TutorRepository repository;

    public TutorService(TutorRepository repository) {
        this.repository = repository;
    }

    public Tutor cadastrar(TutorRequest request) {
        Tutor tutor = new Tutor(request.nome().trim(), request.whatsapp());
        return repository.save(tutor);
    }
}
