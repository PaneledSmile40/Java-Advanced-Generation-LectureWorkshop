package database;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

import entities.Entity;

public interface IDao {

    boolean add(Entity e);
    boolean update(Entity e);
    boolean delete(Integer id);
    List<Entity> readAll();
    Entity findById(int id);

    // metodo comune a tutti i Dao che prepara un bel layout
    default String elenco(){
        List<Entity> lista= readAll();
        String ris="";
        for (Entity e : lista) {
            ris += e.toString() + "\n";
        }
        return ris;
    }

    // // metodo comune a tutti i Dao che fa la ricerca per id direttamente da backend senza usare la clausoila where id = ?
    default Entity readOne(int id){
        Entity e = null;
        for (Entity entity : readAll()) {
            if(entity.getId() == id){
                e = entity;
                break;
            }
        }
        return e;
    }
    

    // questo metodo mi permette di generalizzare tutte le DML:
    // I METODI DI insert,udpate,delete  CHIAMERANNO QUESTO executeUpdate()
    default boolean executeUpdate(Database database, String query, String... params){
        database.openConnection();
        try{
            PreparedStatement ps = database.getConnection().prepareStatement(query);
            for(int i=0; i<params.length; i++){
                ps.setString(i+1, params[i]);
            }
            
            ps.executeUpdate();
            ps.close();
            
            return true;
        } catch (SQLException e1) {
            System.out.println("Controlla la query!");
            e1.printStackTrace();
            return false;
        } finally{
            database.closeConnection();
        }
    }

}
