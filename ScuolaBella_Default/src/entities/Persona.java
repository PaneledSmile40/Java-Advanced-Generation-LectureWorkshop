package entities;

import java.sql.Date;

public class Persona extends Entity {

    private String nome;
    private String cognome;
    private int eta;

    public Persona(Integer id, String nome, String cognome, int eta) {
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

    public int getEta() {
        return eta;
    }

    public void setEta(int eta) {
        this.eta = eta;
    }

    @Override
    public String toString() {
        return "Persona [ " + super.toString() + ", nome=" + nome + ", cognome=" + cognome + ", eta="
                + eta + "]";
    }

}
