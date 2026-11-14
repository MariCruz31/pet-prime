package com.petprime.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "tutores")
public class Tutor extends CadastroBase {

    @Column(nullable = false, length = 11)
    private String whatsapp;

    protected Tutor() {
    }

    public Tutor(String nome, String whatsapp) {
        super(nome);
        this.whatsapp = whatsapp;
    }

    public String getWhatsapp() {
        return whatsapp;
    }

    public void setWhatsapp(String whatsapp) {
        this.whatsapp = whatsapp;
    }
}
