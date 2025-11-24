package database;

import java.util.List;
import java.util.Map;

import entities.Entity;

public interface IDao {

            //  ATTENZIONE - FACOLTATIVO(DA APPROFONDIRE)
    // in questo esempio lavoriamo con liste di mappe dove ogni mappa è un record
    // un'altra modalità molto utilizzata è quella di lavorare con
    // Mappe che hanno:
    // - chiave -> Integer  (che corrisponde all'id dell'oggeto che ha come chiave)
    // - valore -> Entity
    // Map<Integer,Entity> conterrà tutti i record e ogni coppia chiave-valore
    //      al suo interno corrisponderà a un record. (quindi non mi serve più fare una lista)


    // I - primo gruppo di metodi
    // la loro implementazione avviene nella classe Database
    // Se scelgo di impostare il progetto secondo lo schema: (Dao figlio di Database)
    //      -> allora posso inserire questi metodi qui nell'interfaccia
    // Altrimenti (vedi esercizio Negozio, libri, film), se uso lo schema senza ereditarietà,
    //      quindi Database non astratta e ogni Dao implementa IDao
    //      -> allora NON posso inserire questi metodi qui nell'interfaccia
    List<Map<String,String>> rows(String query, String... params);
    // Map<Integer, Map<String,String>> rows(String query, String... params);
    Map<String,String> row(String query, String... params);
    boolean update(String query, String... params);


    // II - secondo gruppo di metodi
    // la loro implementazione avviene nelle classi Dao
    List<Entity> read();
    // Map<Integer,Entity> read();
    Entity read(int id);
    boolean delete(int id);
    boolean create(Entity e);
    boolean update(Entity e);


    // III - terzo gruppo di metodi
    // la loro imlementazione avviene direttamente qui nell'interfaccia (metodi di default)
    default String stampaTutti(){
        String ris = "";
        for (Entity e : read()){
            ris += "\n" + e.toString();
        }
        return ris;
    }

    default String stampaPerId(int id){
        if(read(id) != null)
            return read(id).toString();
        else
            return "record non trovato";
    }

    default int contaElementi(){
        return read().size();
    }



}
