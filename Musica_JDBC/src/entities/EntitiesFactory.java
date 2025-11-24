package entities;

import java.util.Map;

//implements IFactoryEntities<Entity,Map<String,String>
public class EntitiesFactory implements IFactoryEntities {

    private static EntitiesFactory instance;

    private EntitiesFactory() {
    }

    public static synchronized EntitiesFactory getInstance() {
        if (instance == null) {
            instance = new EntitiesFactory();
        }
        return instance;
    }

    public static Entity make(String tipologia) {
        Entity e = null;
        switch (tipologia.toUpperCase()) {
            case "SONG":
                e = new Song();
                break;

            case "ALBUM":
                e = new Album();
                break;
            default:
                System.out.println("ATTENZIONE: tipologia " + tipologia + " non riconosciuta. ERRORE");
                // se il metodo build() è private, posso anche omettere il caso default
        }
        return e;
    }

    // metodo che crea oggetti e li valorizza usando i dati della mappa
    @Override
    public Entity make(Map<String, String> map) {
        Entity e = null;
        if (map.containsKey("tipoOggetto")) {
            String valore = map.get("tipoOggetto");
            e = make(valore);
        }
        map.remove("tipoOggetto");
        if (e != null)
            e.fromMap(map);
        return e;
    }

}
