package factory;

import java.util.Map;

import entities.Aeroplano;
import entities.Entity;
import entities.Passeggero;
import entities.Viaggio;

public abstract class Factory implements entities.IMappable {

    private static Entity make(String type) {
        Entity e = null;
        switch (type.toLowerCase()) {
            case "viaggio":
                e = new Viaggio();
                break;
            case "passeggero":
                e = new Passeggero();
                break;
            case "aeroplano":
                e = new Aeroplano();
                break;
            default:
                System.err.println("Attenzione controllare il tipo passato dai metodi make");
                break;
        }
        return e;
    }

    public static Entity make(Map<String, String> map) {
        Entity e = null;
        if (map.containsKey("tipo")) {
            String tipo = map.get("tipo");
            e = make(tipo);
            map.remove("tipo");
        }
        e.fromMap(map);
        return e;
    }

}
