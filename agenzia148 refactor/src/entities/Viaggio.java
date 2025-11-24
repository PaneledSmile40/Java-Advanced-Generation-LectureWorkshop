package entities;

public class Viaggio extends Entity {

    private String destinazione;
    private double biglietto;

    public Viaggio(int id, String destinazione, double biglietto) {
        super(id);
        this.destinazione = destinazione;
        this.biglietto = biglietto;
    }

    public Viaggio(){
    }

    public String getDestinazione() {
        return destinazione;
    }
    public void setDestinazione(String destinazione) {
        this.destinazione = destinazione;
    }
    public double getBiglietto() {
        return biglietto;
    }
    public void setBiglietto(double biglietto) {
        this.biglietto = biglietto;
    }
    @Override
    public String toString() {
        return "Viaggio [" + super.toString() + ", destinazione=" + destinazione + ", biglietto=" + biglietto + "]";
    }

    

}
