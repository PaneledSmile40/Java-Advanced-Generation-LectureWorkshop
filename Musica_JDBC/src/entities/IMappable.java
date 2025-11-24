package entities;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

public interface IMappable {

    // metodo che legge i dati da una mappa e li assegna alle proprietà di un
    // oggetto
    default void fromMap(Map<String, String> map) {
        for (Method m : this.getClass().getMethods()) {
            if (m.getName().startsWith("set") && m.getParameterCount() == 1) {
                String nome = m.getName().substring(3);// DataRilascio -> dataRilascio
                nome = Character.toLowerCase(nome.charAt(0)) + nome.substring(1);
                if (map.containsKey(nome)) {
                    // se c'è la chiave prendo il valore associato
                    String valore = map.get(nome);
                    // o salto l'iterazione se il valore da passare al set è null
                    if (valore == null)
                        continue;
                    String tipoParametro = m.getParameters()[0].getType().getSimpleName().toLowerCase();
                    try {
                        switch (tipoParametro) {
                            case "string":
                                m.invoke(this, valore);
                                break;
                            case "double":
                                // oppure prima di parsare il valore da string al tipo corretto controllo se è
                                // null
                                // se la riga18 non ci fosse:
                                if (valore != null) {
                                    m.invoke(this, Double.parseDouble(valore));
                                }
                                break;
                            case "int":
                            case "integer":
                                if (valore != null) {
                                    m.invoke(this, Integer.parseInt(valore));
                                }
                                break;
                            default:
                                break;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    // metodo che trasforma i nomi e i valori delle proprietà di un oggetto in una
    // mappa
    default Map<String, String> toMap() {
        Map<String, String> result = new HashMap<>();
        for (Method m : this.getClass().getMethods()) {
            if ((m.getName().startsWith("get") || m.getName().startsWith("is")) &&
                    !m.getName().equalsIgnoreCase("getClass") && m.getParameterCount() == 0) {
                int index = m.getName().startsWith("get") ? 3 : 2;
                String nome = m.getName().substring(index);
                nome = Character.toLowerCase(nome.charAt(0)) + nome.substring(1);
                try {
                    String valore = null;
                    if (index == 2) {
                        valore = m.invoke(this).toString().equalsIgnoreCase("true") ? "1" : "0";
                    } else if (index == 3) {
                        valore = String.valueOf(m.invoke(this));
                    }
                    result.put(nome, valore);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return result;
    }

}
