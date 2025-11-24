import java.util.HashMap;
import java.util.Map;

import entities.Cane;
import entities.Factory;
import entities.Macchina;

// partendo dalle mappe di (stringha, stringa) voglio tirarne fuori degli oggetti
// voglio raggruppare nella classe Factory tutti i metodi delegati a questa funzione specifica
public class App {
    public static void main(String[] args) throws Exception {
        Map<String, String> macchinaMappa = new HashMap<>();
        macchinaMappa.put("id", "43");
        macchinaMappa.put("marca", "Mazda");
        macchinaMappa.put("modello", "RX7");
        macchinaMappa.put("colore", "giallo");
        Macchina macchina = Factory.buildMacchina(macchinaMappa);
        System.out.println(macchina.toString());

        Cane cane = Factory.buildCane(macchinaMappa);
    }
}
