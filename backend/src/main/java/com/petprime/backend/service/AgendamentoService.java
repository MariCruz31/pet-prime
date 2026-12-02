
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
import java.sql.SQLException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AgendamentoService {

    private static final Logger log =
        LoggerFactory.getLogger(AgendamentoService.class);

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

        for (RegraAgendamento regra : regras) {
            regra.validar(request);
        }

        Tutor tutor = tutorService.cadastrar(request.tutor());
        Pet pet = petService.cadastrar(request.pet(), tutor);

        Agendamento novo = new Agendamento(
            pet,
            request.servico(),
            request.cortesia(),
            request.data(),
            request.horario(),
            request.observacoes()
        );

        try {
            Agendamento salvo = agendamentoRepository.saveAndFlush(novo);

            return new AgendamentoResponse(
                salvo.getId(),
                tutor.getNome(),
                pet.getNome(),
                salvo.getServico(),
                salvo.getCortesia(),
                salvo.getData(),
                salvo.getHorario(),
                salvo.getObservacoes(),
                "Agendamento confirmado com sucesso"
            );

        } catch (DataIntegrityViolationException ex) {

            if (conflitoDeHorario(ex)) {
                throw new HorarioIndisponivelException(
                    "Horario ja preenchido. Escolha outro horario"
                );
            }

            log.error("Erro de integridade ao salvar agendamento", ex);
            throw ex;
        }
    }

    private boolean conflitoDeHorario(DataIntegrityViolationException ex) {
        Throwable causa = ex;

        while (causa != null) {
            if (causa instanceof SQLException sql
                && "23505".equals(sql.getSQLState())
                && sql.getMessage() != null
                && sql.getMessage().toUpperCase(Locale.ROOT)
                    .contains("UK_AGENDAMENTO_DATA_HORARIO")) {
                return true;
            }

            causa = causa.getCause();
        }

        return false;
    }

    @Transactional(readOnly = true)
    public HorariosDisponiveisResponse consultarHorarios(LocalDate data) {

        LocalDate hoje = LocalDate.now(PoliticaAgendamento.FUSO);

        if (data.isBefore(hoje) || data.getDayOfWeek() == DayOfWeek.SUNDAY) {
            return new HorariosDisponiveisResponse(data, List.of());
        }

        Set<LocalTime> ocupados = agendamentoRepository.findByData(data)
            .stream()
            .map(Agendamento::getHorario)
            .collect(Collectors.toSet());

        LocalTime agora = LocalTime.now(PoliticaAgendamento.FUSO);

        List<HorarioResponse> horarios = PoliticaAgendamento.HORARIOS
            .stream()
            .map(horario -> new HorarioResponse(
                horario,
                !ocupados.contains(horario)
                    && (!data.equals(hoje) || horario.isAfter(agora))
            ))
            .toList();

        return new HorariosDisponiveisResponse(data, horarios);
    }
}
