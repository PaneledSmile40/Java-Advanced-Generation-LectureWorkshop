package database;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import entities.Entity;
import entities.Persona;

public class PersonaDao implements IDao {

    private Database database;

    public PersonaDao() {
        database = new Database("scuola_bella");
    }

    // public PersonaDao(String nomeDb) {
    //     database = new Database(nomeDb);
    // }

    // CREATE
    public boolean add(Entity e){
        database.openConnection();
        String insert = "insert into persone(nome, cognome, data_nascita) values (?, ?, ?);";


        try{
            PreparedStatement ps = database.getConnection().prepareStatement(insert);
            if (e instanceof Persona p) {
                ps.setString(1, p.getNome());
                ps.setString(2, p.getCognome());
                ps.setDate(3, p.getDataNascita());
                ps.executeUpdate();
                ps.close();
            }
            
            return true;
        } catch (SQLException e1) {
            System.out.println("Controlla la query!");
            e1.printStackTrace();
            return false;
        } finally{
            database.closeConnection();
        }
        
    }

    @Override
    public boolean update(Entity e) {
       database.openConnection();
        String update = "update persone set nome = ?, cognome=?, data_nascita=? where id=?;";

        try{
            PreparedStatement ps = database.getConnection().prepareStatement(update);
            if (e instanceof Persona p) {
                ps.setString(1, p.getNome());
                ps.setString(2, p.getCognome());
                ps.setDate(3, p.getDataNascita());
                ps.setInt(4, p.getId());
                ps.executeUpdate();
                ps.close();
            }
            
            return true;
        } catch (SQLException e1) {
            System.out.println("Controlla la query!");
            e1.printStackTrace();
            return false;
        } finally{
            database.closeConnection();
        }
    }

    @Override
    public boolean delete(Integer id) {
        database.openConnection();
        String delete = "delete from persone where id = ?;";

        try{
            PreparedStatement ps = database.getConnection().prepareStatement(delete);
            
            ps.setInt(1, id);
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

    @Override
    public List<Entity> readAll() {
        List<Entity> readAll = new ArrayList<>();
        String query = "select * from persone";
        PreparedStatement ps = null;
        ResultSet rs =null;
        database.openConnection();

        try{
            ps = database.getConnection().prepareStatement(query);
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

    public Entity findById(int id){
        return null;
    }

    
    
}
