package com.generation.dao;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.generation.database.Database;
import com.generation.entities.Entity;
import com.generation.entities.Persona;

public class PersonaDaoStep2 implements IDao {

    private Database database;

    public PersonaDaoStep2() {
        database = new Database("scuola_bella");
    }

    @Override
    public boolean add(Entity e) {
        String insert = "insert into persone(nome, cognome, data_nascita) values (?, ?, ?);";

        return executeUpdate(database, insert, ((Persona) e).getNome(),
                ((Persona) e).getCognome(),
                ((Persona) e).getDataNascita() + "");

    }

    @Override
    public boolean update(Entity e) {

        String update = "update persone set nome = ?, cognome=?, data_nascita=? where id=?;";
        return executeUpdate(database, update, ((Persona) e).getNome(),
                ((Persona) e).getCognome(),
                ((Persona) e).getDataNascita() + "",
                e.getId() + "");
    }

    @Override
    public boolean delete(Integer id) {

        String delete = "delete from persone where id = ?;";
        return executeUpdate(database, delete, (id + ""));
    }

    @Override
    public List<Entity> readAll() {

        String query = "select * from persone";
        List<Entity> queryResuList = new ArrayList<>();
        PreparedStatement ps = null;
        ResultSet rs = null;
        database.openConnection();

        try {
            ps = database.getConnection().prepareStatement(query);
            rs = ps.executeQuery();
            int id;
            String nome;
            String cognome;
            Date dataNascita;
            while (rs.next()) {
                id = rs.getInt(1);
                nome = rs.getString("nome");
                cognome = rs.getString(3);
                dataNascita = rs.getDate(4);

                Entity e = new Persona(id, nome, cognome, dataNascita);
                queryResuList.add(e);
            }
            ps.close();
            rs.close();
        } catch (SQLException e1) {
            System.out.println("Problema nel readAll di PersonaDao");
            e1.printStackTrace();
        } finally {
            database.closeConnection();
        }

        return queryResuList;
    }

    @Override
    public List<Entity> listaPersone() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listaPersone'");
    }

    @Override
    public boolean delete(String nome, String cognome) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    }

}
