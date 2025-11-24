package entities;

import java.util.Map;

// questa classe conterrà dei metodi per creare oggetti degli altri modelli
//  sarà la delegata ad istanziare i vari oggetti

// i metodi saranno statici
//  saranno uno per ogni classe modello
public abstract class Factory {

    // metodo generale...
    // se non voglio che sia accessibile dall'esterno posso renderlo private
    private static Entity build(String tipologia, Map<String, String> mappa) {
        Entity e = null;
        if (mappa != null) {
            switch (tipologia.toUpperCase()) {
                case "MACCHINA":
                    e = new Macchina();
                    e.setId(Integer.parseInt(mappa.get("id")));
                    ((Macchina) e).setMarca(mappa.get("marca"));
                    if (mappa.containsKey("modello"))
                        ((Macchina) e).setModello(mappa.get("modello"));
                    ((Macchina) e).setColore(mappa.get("colore"));
                    break;

                case "CANE":
                    e = new Cane(
                            Integer.parseInt(mappa.get("id")),
                            mappa.get("razza"),
                            mappa.get("colore"),
                            Integer.parseInt(mappa.get("eta")));
                    break;

                case "PERSONA":
                    e = new Persona(
                            Integer.parseInt(mappa.get("id")),
                            mappa.get("nominativo"),
                            mappa.get("professione"),
                            Integer.parseInt(mappa.get("eta")));
                    break;

                default:
                    System.out.println("ATTENZIONE: tipologia " + tipologia + " non riconosciuta. ERRORE");
                    break;
                // se il metodo build() è private, posso anche omettere il caso default
            }
        }
        return e;
    }

    // qui sotto avro tanti metodi quante sono le classi modello da cui voglio
    // istanziare i miei oggetti

    public static Macchina buildMacchina(Map<String, String> mappa) {
        return (Macchina) build("macchina", mappa);
    }

    public static Cane buildCane(Map<String, String> mappa) {
        return (Cane) build("cane", mappa);
    }

    public static Persona buildPersona(Map<String, String> mappa) {
        return (Persona) build("persona", mappa);
    }

}
