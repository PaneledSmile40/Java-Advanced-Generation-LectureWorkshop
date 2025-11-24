package entities;

public class Cane extends Entity {
    private String razza;
    private String colore;
    private int eta;
    public Cane(int id, String razza, String colore, int eta) {
        super(id);
        this.razza = razza;
        this.colore = colore;
        this.eta = eta;
    }
    public String getRazza() {
        return razza;
    }
    public void setRazza(String razza) {
        this.razza = razza;
    }
    public String getColore() {
        return colore;
    }
    public void setColore(String colore) {
        this.colore = colore;
    }
    public int getEta() {
        return eta;
    }
    public void setEta(int eta) {
        this.eta = eta;
    }
    @Override
    public String toString() {
        return "Cane [razza=" + razza + ", colore=" + colore + ", eta=" + eta + "]";
    }
    
}
