package com.petprime.backend.service;

import com.petprime.backend.dto.AgendamentoRequest;
import com.petprime.backend.dto.AgendamentoResponse;
import com.petprime.backend.dto.HorarioResponse;
import com.petprime.backend.dto.HorariosDisponiveisResponse;
import com.petprime.backend.entity.Agendamento;
import com.petprime.backend.entity.Pet;
import com.petprime.backend.entity.Tutor;
import com.petprime.backend.exception.HorarioIndisponivelException;
import com.petprime.backend.repository.AgendamentoRepository;
import com.petprime.backend.validation.PoliticaAgendamento;
import com.petprime.backend.validation.RegraAgendamento;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AgendamentoService {

    private final TutorService tutorService;
    private final PetService petService;
    private final AgendamentoRepository agendamentoRepository;
    private final List<RegraAgendamento> regras;

    public AgendamentoService(
        TutorService tutorService,
        PetService petService,
        AgendamentoRepository agendamentoRepository,
        List<RegraAgendamento> regras
    ) {
        this.tutorService = tutorService;
        this.petService = petService;
        this.agendamentoRepository = agendamentoRepository;
        this.regras = regras;
    }

    @Transactional
    public AgendamentoResponse cadastrar(AgendamentoRequest request) {
        // Polimorfismo: cada implementacao aplica sua regra por meio da interface.
        for (RegraAgendamento regra : regras) {
            regra.validar(request);
        }

        Tutor tutor = tutorService.cadastrar(request.tutor());
        Pet pet = petService.cadastrar(request.pet(), tutor);

        Agendamento novo = new Agendamento(
            pet, request.servico(), request.data(), request.horario()
        );

        try {
            // O UNIQUE do banco protege contra duas reservas simultaneas.
            Agendamento salvo = agendamentoRepository.saveAndFlush(novo);
            return new AgendamentoResponse(
                salvo.getId(), tutor.getNome(), pet.getNome(), salvo.getServico(),
                salvo.getData(), salvo.getHorario(), "Agendamento confirmado com sucesso"
            );
        } catch (DataIntegrityViolationException ex) {
            throw new HorarioIndisponivelException("Horario ja preenchido. Escolha outro horario");
        }
    }

    @Transactional(readOnly = true)
    public HorariosDisponiveisResponse consultarHorarios(LocalDate data) {
        LocalDate hoje = LocalDate.now(PoliticaAgendamento.FUSO);
        if (data.isBefore(hoje) || data.getDayOfWeek() == DayOfWeek.SUNDAY) {
            return new HorariosDisponiveisResponse(data, List.of());
        }

        Set<LocalTime> ocupados = agendamentoRepository.findByData(data).stream()
            .map(Agendamento::getHorario)
            .collect(Collectors.toSet());

        LocalTime agora = LocalTime.now(PoliticaAgendamento.FUSO);
        List<HorarioResponse> horarios = PoliticaAgendamento.HORARIOS.stream()
            .map(horario -> new HorarioResponse(
                horario,
                !ocupados.contains(horario) && (!data.equals(hoje) || horario.isAfter(agora))
            ))
            .toList();

        return new HorariosDisponiveisResponse(data, horarios);
    }
}
