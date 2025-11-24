package entities;

public class Macchina extends Entity {
    private String colore;
    private String marca;
    private String modello;

    public Macchina() {
        super();
    }

    public Macchina(int id, String colore, String marca, String modello) {
        super(id);
        this.colore = colore;
        this.marca = marca;
        this.modello = modello;
    }

    public String getColore() {
        return colore;
    }

    public void setColore(String colore) {
        this.colore = colore;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModello() {
        return modello;
    }

    public void setModello(String modello) {
        this.modello = modello;
    }

    @Override
    public String toString() {
        return "Macchina [colore=" + colore + ", marca=" + marca + ", modello=" + modello + "]";
    }

}
