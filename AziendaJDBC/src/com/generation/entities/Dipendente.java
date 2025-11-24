package com.generation.entities;

public class Dipendente extends Entity{

    private String nome;
    private String cognome;
    private Integer eta;
    //private Integer id_manager;
   
    public Dipendente() {
    }

    public Dipendente(Integer id, String nome, String cognome, Integer eta) {
        super(id);
        this.nome = nome;
        this.cognome = cognome;
        this.eta = eta;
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

    public Integer getEta() {
        return eta;
    }

    public void setEta(Integer eta) {
        this.eta = eta;
    }

    @Override
    public String toString() {
        return "Dipendente " + super.toString() +
                " [nome=" + nome + ", cognome=" + cognome + ", eta=" + eta;
    }

   

    
}
