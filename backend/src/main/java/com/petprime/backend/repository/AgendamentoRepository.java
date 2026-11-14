package com.petprime.backend.repository;

import com.petprime.backend.entity.Agendamento;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {

    boolean existsByDataAndHorario(LocalDate data, LocalTime horario);

    List<Agendamento> findByData(LocalDate data);
}
