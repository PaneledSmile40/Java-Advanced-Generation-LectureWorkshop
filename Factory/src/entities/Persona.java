package entities;

public class Persona extends Entity {
    private String nominativo;
    private String professione;
    private int eta;
    public Persona(int id, String nominativo, String professione, int eta) {
        super(id);
        this.nominativo = nominativo;
        this.professione = professione;
        this.eta = eta;
    }
    public String getNominativo() {
        return nominativo;
    }
    public void setNominativo(String nominativo) {
        this.nominativo = nominativo;
    }
    public String getProfessione() {
        return professione;
    }
    public void setProfessione(String professione) {
        this.professione = professione;
    }
    public int getEta() {
        return eta;
    }
    public void setEta(int eta) {
        this.eta = eta;
    }
    @Override
    public String toString() {
        return "Persona [nominativo=" + nominativo + ", professione=" + professione + ", eta=" + eta + "]";
    }
    
}
