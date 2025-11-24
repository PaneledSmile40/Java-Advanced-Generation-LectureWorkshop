package entities;

public class Viaggio extends Entity {
    private String destinazione;
    private Double biglietto;

    public Viaggio(int id, String destinazione, Double biglietto) {
        super(id);
        this.destinazione = destinazione;
        this.biglietto = biglietto;
    }

    public String getDestinazione() {
        return destinazione;
    }

    public void setDestinazione(String destinazione) {
        this.destinazione = destinazione;
    }

    public Double getBiglietto() {
        return biglietto;
    }

    public void setBiglietto(Double biglietto) {
        this.biglietto = biglietto;
    }

    @Override
    public String toString() {
        return super.toString() + " " + destinazione + " " + biglietto;
    }
}
