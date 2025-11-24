package entities;

import java.util.Map;

public abstract class Factory {

    private static Entity build(String tipologia, Map<String, String> mappa) {
        Entity e = null;
        if (mappa != null) {
            switch (tipologia.toUpperCase()) {
                case "VIAGGIO":
                    e = new Viaggio(
                            Integer.parseInt(mappa.get("id")),
                            mappa.get("destinazione"),
                            Double.parseDouble(mappa.get("biglietto")));

                    break;

                case "PASSEGGERO":
                    e = new Passeggero(
                            Integer.parseInt(mappa.get("id")),
                            mappa.get("nominativo"),
                            Integer.parseInt(mappa.get("eta")),
                            Integer.parseInt(mappa.get("idViaggio")));
                    break;

                default:
                    System.out.println("ATTENZIONE: tipologia " + tipologia + " non riconosciuta. ERRORE");
                    break;
            }
        }
        return e;
    }

    public static Viaggio buildViaggio(Map<String, String> mappa) {
        return (Viaggio) build("viaggio", mappa);
    }

    public static Passeggero buildPasseggero(Map<String, String> mappa) {
        return (Passeggero) build("passeggero", mappa);
    }

}