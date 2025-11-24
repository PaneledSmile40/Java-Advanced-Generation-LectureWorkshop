package factory;

import java.sql.Date;
import java.util.Map;

import entities.Aeroplano;
import entities.Entity;
import entities.Passeggero;
import entities.Viaggio;

public abstract class FactoryOLD {

    private static Entity make(String type, Map<String, String> map) {
        Entity e = null;
        if (map != null) {
            switch (type.toLowerCase()) {
                case "viaggio":
                    e = new Viaggio();
                    e.setId(Integer.parseInt(map.get("id")));
                    ((Viaggio) e).setDestinazione(map.get("destinazione"));
                    ((Viaggio) e).setBiglietto(Double.parseDouble(map.get("biglietto")));
                    break;
                case "passeggero":
                    e = new Passeggero();
                    e.setId(Integer.parseInt(map.get("id")));
                    ((Passeggero) e).setNominativo(map.get("nominativo"));
                    ((Passeggero) e).setEta(Integer.parseInt(map.get("eta")));
                    break;
                case "aeroplano":
                    e = new Aeroplano();
                    e.setId(Integer.parseInt(map.get("id")));
                    ((Aeroplano) e).setCompagnia(map.get("compagnia"));
                    ((Aeroplano) e).setModello(map.get("modello"));
                    ((Aeroplano) e).setDataProssimaManutenzione(Date.valueOf(map.get("dataProssimaManutenzione")));
                    break;
                default:
                    System.err.println("Attenzione controllare il tipo passato dai metodi make");
                    break;

            }
        }
        return e;
    }

    public static Viaggio makeViaggio(Map<String, String> map) {
        String tipo = "viaggio";
        Viaggio viaggio = (Viaggio) make(tipo, map);
        return viaggio;
    }

    public static Passeggero makePasseggero(Map<String, String> map) {
        return (Passeggero) make("passeggero", map);
    }

    public static Aeroplano makeAeroplano(Map<String, String> map) {
        return (Aeroplano) make("aeroplano", map);
    }

}
