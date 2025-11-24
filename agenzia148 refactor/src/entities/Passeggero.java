package entities;
// supponendo che ci sia anche una tabella passeggeri, creiamo la classe corrispondente
public class Passeggero extends Entity {
    
    private String nominativo;
    private int eta;

    public Passeggero(int id, String nominativo, int eta) {
        super(id);
        setNominativo(nominativo);
        setEta(eta);
    }

    public Passeggero(){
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
    @Override
    public String toString() {
        return "Passeggero [" + super.toString() + "nominativo=" + nominativo + ", eta=" + eta + "]";
    }
    


}
