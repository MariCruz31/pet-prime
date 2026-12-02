
package com.petprime.backend.entity;

import com.petprime.backend.enums.Cortesia;
import com.petprime.backend.enums.TipoServico;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(
    name = "agendamentos",
    uniqueConstraints = @UniqueConstraint(
        name = "uk_agendamento_data_horario",
        columnNames = {"data_agendamento", "horario"}
    )
)
public class Agendamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "pet_id", nullable = false)
    private Pet pet;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TipoServico servico;

    @Enumerated(EnumType.STRING)
    @Column(length = 30)
    private Cortesia cortesia;

    @Column(name = "data_agendamento", nullable = false)
    private LocalDate data;

    @Column(nullable = false)
    private LocalTime horario;

    @Column(length = 300)
    private String observacoes;

    protected Agendamento() {
    }

    public Agendamento(
        Pet pet,
        TipoServico servico,
        LocalDate data,
        LocalTime horario
    ) {
        this(pet, servico, Cortesia.NENHUMA, data, horario);
    }

    public Agendamento(
        Pet pet,
        TipoServico servico,
        Cortesia cortesia,
        LocalDate data,
        LocalTime horario
    ) {
        this(pet, servico, cortesia, data, horario, null);
    }

    public Agendamento(
        Pet pet,
        TipoServico servico,
        Cortesia cortesia,
        LocalDate data,
        LocalTime horario,
        String observacoes
    ) {
        this.pet = pet;
        this.servico = servico;
        this.cortesia = cortesia != null ? cortesia : Cortesia.NENHUMA;
        this.data = data;
        this.horario = horario;
        this.observacoes = observacoes;
    }

    public Long getId() {
        return id;
    }

    public Pet getPet() {
        return pet;
    }

    public TipoServico getServico() {
        return servico;
    }

    public Cortesia getCortesia() {
        return cortesia != null ? cortesia : Cortesia.NENHUMA;
    }

    public LocalDate getData() {
        return data;
    }

    public LocalTime getHorario() {
        return horario;
    }

    public String getObservacoes() {
        return observacoes;
    }
}
