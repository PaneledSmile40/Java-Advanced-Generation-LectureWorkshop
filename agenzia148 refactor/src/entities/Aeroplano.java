package entities;

import java.sql.Date;

public class Aeroplano extends Entity{
    private String compagnia;
    private String modello;
    private Date dataProssimaManutenzione;
    
    public Aeroplano() {
    }

    public Aeroplano(int id, String compagnia, String modello, Date dataProssimaManutenzione) {
        super(id);
        this.compagnia = compagnia;
        this.modello = modello;
        this.dataProssimaManutenzione = dataProssimaManutenzione;
    }

    public String getCompagnia() {
        return compagnia;
    }

    public void setCompagnia(String compagnia) {
        this.compagnia = compagnia;
    }

    public String getModello() {
        return modello;
    }

    public void setModello(String modello) {
        this.modello = modello;
    }

    public Date getDataProssimaManutenzione() {
        return dataProssimaManutenzione;
    }

    public void setDataProssimaManutenzione(Date dataProssimaManutenzione) {
        this.dataProssimaManutenzione = dataProssimaManutenzione;
    }

    @Override
    public String toString() {
        return "Aeroplano [compagnia=" + compagnia + ", modello=" + modello + ", dataProssimaManutenzione="
                + dataProssimaManutenzione + "]";
    }

    
    

}
