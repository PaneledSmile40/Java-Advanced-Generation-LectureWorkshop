package database;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import entities.Entity;
import entities.Persona;

public class PersonaDaoStep2 implements IDao {

    private Database database;

    public PersonaDaoStep2() {
        database = new Database("scuola_bella");
    }

    // public PersonaDao(String nomeDb) {
    //     database = new Database(nomeDb);
    // }


    //  INTRODUCIAMO DUE METODI GENERALI CHE VENGONO RICHIMATI DAI CRUD CLASSICI CHE ABBIAMO VISTO NELLO STEP1

    // per generalizzare i metodi di update utilizzo i varargs
    // String... params come parametro significa che vengono accettate quante stringhe voglio, da 0 a n
    // posso accedere ad ognuna delle stringhe tramite il vettore di stringhe params

    // executeUpdate() visto che è generico l'ho spostato nell'IDAO (l'abbiamo definito poco eleganete)

    // questo metodo mi permette di generalizzare tutte LE QUERY: select * from persone where id = ?:
    // I METODI DI select readAll() e findById() CHIAMERANNO QUESTO executeQuery()
    // non posso spostare questo metodo fuori dal DAO perchè contiene gli oggetti Persona e non avrebbe senso spostarlo
    public List<Entity> executeQuery(String query, String... params){
        List<Entity> readAll = new ArrayList<>();
        PreparedStatement ps = null;
        ResultSet rs =null;
        database.openConnection();

        try{
            ps = database.getConnection().prepareStatement(query);
            for(int i=0; i<params.length; i++){
                ps.setString(i+1, params[i]);
            }
            rs = ps.executeQuery();
            int id;
            String nome;
            String cognome;
            Date dataNascita;
            while(rs.next()){
                id = rs.getInt(1);
                nome = rs.getString("nome");
                cognome = rs.getString(3);
                dataNascita = rs.getDate(4);

                Entity e = new Persona(id, nome, cognome, dataNascita);
                readAll.add(e);
            }
            ps.close();
            rs.close();
        } catch(SQLException e1){
            System.out.println("Problema nel readAll di PersonaDao");
            e1.printStackTrace();
        } finally{
            database.closeConnection();
        }

        return readAll;
    }

    // NB: possiamo utilizzare invece che List<Entity> -->   Map<Integer, Entity>
    // per ora non lo utilizziamo ma sappiamo che è una possibilità
    public Map<Integer, Entity> executeQueryMappe(String query, String... params){
        Map<Integer, Entity> readAll = new HashMap<>();
        PreparedStatement ps = null;
        ResultSet rs =null;
        database.openConnection();

        try{
            ps = database.getConnection().prepareStatement(query);
            for(int i=0; i<params.length; i++){
                ps.setString(i+1, params[i]);
            }
            rs = ps.executeQuery();
            int id;
            String nome;
            String cognome;
            Date dataNascita;
            while(rs.next()){
                id = rs.getInt(1);
                nome = rs.getString("nome");
                cognome = rs.getString(3);
                dataNascita = rs.getDate(4);

                Entity e = new Persona(id, nome, cognome, dataNascita);
                readAll.put(id , e);
            }
            ps.close();
            rs.close();
        } catch(SQLException e1){
            System.out.println("Problema nel readAll di PersonaDao");
            e1.printStackTrace();
        } finally{
            database.closeConnection();
        }

        return readAll;
    }


    //  -------------   METODI CRUD  -----------------

    // CREATE
    public boolean add(Entity e){
        String insert = "insert into persone(nome, cognome, data_nascita) values (?, ?, ?);";

        return executeUpdate(database, insert, ((Persona) e).getNome(),
                                    ((Persona) e).getCognome(),
                                    ((Persona) e).getDataNascita()+""
                            );
        
    }

    @Override
    public boolean update(Entity e) {

        String update = "update persone set nome = ?, cognome=?, data_nascita=? where id=?;";
        return executeUpdate(database, update, ((Persona) e).getNome(),
                                    ((Persona) e).getCognome(),
                                    ((Persona) e).getDataNascita()+"",
                                    e.getId()+""
                            );
    }

    @Override
    public boolean delete(Integer id) {

        String delete = "delete from persone where id = ?;";
        return executeUpdate(database, delete, id+""
                            );
    }


    

    public Entity findById(int id){
        String query = "select * from persone where id= ?";
        Entity e = executeQuery(query, id+"").get(0);

        return e;

        // return executeQuery("select * from persone where id= ?", id+"").get(0);
    }


    @Override
    public List<Entity> readAll() {
        
        String query = "select * from persone";
        List<Entity> readAll = executeQuery(query);
        return readAll;

        // return executeQuery(query);
    }

    
    
}

