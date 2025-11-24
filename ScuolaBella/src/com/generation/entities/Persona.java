package com.generation.entities;

import java.sql.Date;

public class Persona extends Entity {

    private String nome;
    private String cognome;
    private Date dataNascita;

    public Persona() {
        super();
    }

    public Persona(Integer id, String nome, String cognome, Date dataNascita) {
        super(id);
        this.nome = nome;
        this.cognome = cognome;
        this.dataNascita = dataNascita;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public Date getDataNascita() {
        return dataNascita;
    }

    public void setDataNascita(Date dataNascita) {
        this.dataNascita = dataNascita;
    }

    @Override
    public String toString() {
        return "Persona [nome=" + nome + ", cognome=" + cognome + ", data di nascita=" + dataNascita + ", toString()="
                + super.toString()
                + "]";
    }

}
