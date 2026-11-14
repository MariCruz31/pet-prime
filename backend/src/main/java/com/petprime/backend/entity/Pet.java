package com.petprime.backend.entity;

import com.petprime.backend.enums.Especie;
import com.petprime.backend.enums.Porte;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "pets")
public class Pet extends CadastroBase {

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Especie especie;

    @Column(nullable = false, length = 100)
    private String raca;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Porte porte;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tutor_id", nullable = false)
    private Tutor tutor;

    protected Pet() {
    }

    public Pet(String nome, Especie especie, String raca, Porte porte, Tutor tutor) {
        super(nome);
        this.especie = especie;
        this.raca = raca;
        this.porte = porte;
        this.tutor = tutor;
    }

    public Especie getEspecie() {
        return especie;
    }

    public String getRaca() {
        return raca;
    }

    public Porte getPorte() {
        return porte;
    }

    public Tutor getTutor() {
        return tutor;
    }
}
