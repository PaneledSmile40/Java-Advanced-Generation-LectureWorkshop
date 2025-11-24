package com.generation.entities;

public class Studente extends Entity{

    private String nome;
    private String cognome;
    private Integer eta;
    private String dataNascita;
    private String colore;
    private Double altezza;
    //private Integer id_manager;
   
    public Studente() {
    }

    public Studente(Integer id, String nome, String cognome, String dataNascita, String colore, Double altezza) {
        super(id);
        this.nome = nome;
        this.cognome = cognome;
        this.dataNascita = dataNascita;
        this.colore = colore;
        this.altezza = altezza;
    }

    

    public void setDataNascita(String dataNascita) {
        this.dataNascita = dataNascita;
    }
    public void setColore(String colore) {
        this.colore = colore;
    }
    public void setAltezza(Double altezza) {
        this.altezza = altezza;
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

    @Override
    public String toString() {
        return "Studente " + super.toString() +
                " [nome=" + nome + ", cognome=" + cognome + ", data di nascita=" + eta + ", colore preferito=" + colore + ", altezza=" + altezza + "]";
    }

    public String getDataNascita() {
        return dataNascita;
    }

    public String getColore() {
        return colore;
    }

    public Double getAltezza() {
        return altezza;
    }

   

    
}
