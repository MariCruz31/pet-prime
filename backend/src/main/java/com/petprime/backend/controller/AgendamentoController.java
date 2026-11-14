package com.petprime.backend.controller;

import com.petprime.backend.dto.AgendamentoRequest;
import com.petprime.backend.dto.AgendamentoResponse;
import com.petprime.backend.dto.HorariosDisponiveisResponse;
import com.petprime.backend.service.AgendamentoService;
import jakarta.validation.Valid;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/agendamentos")
@CrossOrigin(origins = "http://localhost:4200")
public class AgendamentoController {

    private final AgendamentoService service;

    public AgendamentoController(AgendamentoService service) {
        this.service = service;
    }

    @GetMapping("/horarios")
    public HorariosDisponiveisResponse consultarHorarios(
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data
    ) {
        return service.consultarHorarios(data);
    }

    @PostMapping
    public ResponseEntity<AgendamentoResponse> cadastrar(
        @Valid @RequestBody AgendamentoRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.cadastrar(request));
    }
}
