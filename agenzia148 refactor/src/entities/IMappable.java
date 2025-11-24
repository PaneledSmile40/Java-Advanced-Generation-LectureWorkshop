package entities;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

public interface IMappable {
    default Map<String, String> toMap(Entity e) {
        Map<String, String> ris = new HashMap<>();
        boolean check = false;
        String chiave = "";
        String valore = "";

        for (Method m : this.getClass().getMethods()) {
            if (m.getName().startsWith("get") && !"getClass".equals(m.getName())) {
                chiave = m.getName().substring(3);
                check = true;
            } else if (m.getName().startsWith("is")) {
                chiave = m.getName().substring(2);
                check = true;
            }
            if (check) {

                chiave = chiave.substring(0, 1).toLowerCase() + chiave.substring(1);
                try {
                    valore = String.valueOf(m.invoke(this));
                } catch (Exception ex) {
                    System.out.println("Errore nel metodo toMap() durante l'invocazione di " + m.getName());
                    ex.printStackTrace();
                }

                ris.put(chiave, valore);
                check = false;
            }
        }

        return ris;
    }

    // voglio che da una mappa string,string si possa popolare un oggetto

    default void fromMap(Map<String, String> mp) {
        String chiave = "";
        String valore = "";

        for (Method m : this.getClass().getMethods()) {
            if (m.getName().startsWith("set")) {
                chiave = m.getName().substring(3);
                chiave = chiave.substring(0, 1).toLowerCase() + chiave.substring(1);

                if (mp.containsKey(chiave)) {
                    valore = mp.get(chiave);
                    try {
                        Class<?>[] paramTypes = m.getParameterTypes();
                        if (paramTypes.length == 1) {
                            Class<?> paramType = paramTypes[0];
                            if (paramType == String.class) {
                                m.invoke(this, valore);
                            } else if (paramType == int.class || paramType == Integer.class) {
                                m.invoke(this, Integer.parseInt(valore));
                            } else if (paramType == boolean.class || paramType == Boolean.class) {
                                m.invoke(this, Boolean.parseBoolean(valore));
                            } else if (paramType == long.class || paramType == Long.class) {
                                m.invoke(this, Long.parseLong(valore));
                            } else if (paramType == double.class || paramType == Double.class) {
                                m.invoke(this, Double.parseDouble(valore));
                            } else if (paramType == float.class || paramType == Float.class) {
                                m.invoke(this, Float.parseFloat(valore));
                            } else {
                                System.out.println("Tipo di parametro non supportato per il metodo " + m.getName());
                            }
                        }
                    } catch (Exception ex) {
                        System.out.println("Errore nel metodo fromMap() durante l'invocazione di " + m.getName());
                        ex.printStackTrace();
                    }
                }

            }
        }
    }

}