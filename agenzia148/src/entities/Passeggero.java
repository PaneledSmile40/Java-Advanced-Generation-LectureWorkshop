package entities;

public class Passeggero extends Entity {
    private String nominativo;
    private int eta;
    private int idViaggio;

    public Passeggero(int id, String nominativo, int eta, int idViaggio) {
        super(id);
        this.nominativo = nominativo;
        this.eta = eta;
        this.idViaggio = idViaggio;
    }

    public String getNominativo() {
        return nominativo;
    }

    public void setNominativo(String nominativo) {
        this.nominativo = nominativo;
    }

    public int getEta() {
        return eta;
    }

    public void setEta(int eta) {
        this.eta = eta;
    }

    public int getIdViaggio() {
        return idViaggio;
    }

    public void setIdViaggio(int idViaggio) {
        this.idViaggio = idViaggio;
    }

    @Override
    public String toString() {
        return super.toString() + " " + nominativo + " " + eta + " " + idViaggio;
    }
}
