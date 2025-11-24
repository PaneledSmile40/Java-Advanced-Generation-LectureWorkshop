package com.generation.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.generation.database.Database;
import com.generation.entities.Entity;
import com.generation.entities.Persona;

public class PersonaDAO implements IDao {

    private Database database;

    public PersonaDAO() {
        database = new Database("scuola_bella");
    }

    public boolean executeUpdate(String query, String... params) {
        database.openConnection();
        try {
            PreparedStatement ps = database.getConnection().prepareStatement(query);
            for (int i = 0; i < params.length; i++) {
                ps.setString(i + 1, params[i]);
            }

            ps.executeUpdate();
            ps.close();

            return true;
        } catch (SQLException e1) {
            System.out.println("Controlla la query!");
            e1.printStackTrace();
            return false;
        } finally {
            database.closeConnection();
        }
    }

    @Override
    public boolean add(Entity e) {

        String insert = "INSERT INTO persone (nome, cognome, data_nascita) VALUES (?, ?, ?)";

        return executeUpdate(insert, ((Persona) e).getNome(),
                ((Persona) e).getCognome(),
                ((Persona) e).getDataNascita() + "");
    }

    @Override
    public boolean update(Entity e) {

        String update = "UPDATE persone SET nome = ?, cognome = ?, data_nascita = ? WHERE id = ?";
        return executeUpdate(update, ((Persona) e).getNome(),
                ((Persona) e).getCognome(),
                ((Persona) e).getDataNascita() + "",
                e.getId() + "");
    }

    @Override
    public boolean delete(Integer id) {

        String delete = "DELETE FROM persone WHERE id = ?";

        return executeUpdate(delete, id + "");
    }

    public List<Map<String, String>> executeQuery00(String query, String... params) {
        database.openConnection();
        try {
            PreparedStatement ps = database.getConnection().prepareStatement(query);
            for (int i = 0; i < params.length; i++) {
                ps.setString(i + 1, params[i]);
            }
            ResultSet rs = ps.executeQuery();
            ps.close();

            List<Map<String, String>> results = new ArrayList<>();
            while (rs.next()) {
                Map<String, String> row = new java.util.TreeMap<>();
                for (int i = 1; i <= rs.getMetaData().getColumnCount(); i++) {
                    row.put(rs.getMetaData().getColumnLabel(i), rs.getString(i));
                }
                results.add(row);
            }
            rs.close();

            return results;

        } catch (SQLException e1) {
            System.out.println("Controlla la query!");
            e1.printStackTrace();
            return null;
        } finally {
            database.closeConnection();
        }
    }

    public List<Entity> executeQuery01(String query, String... params) {
        database.openConnection();
        try {
            PreparedStatement ps = database.getConnection().prepareStatement(query);
            for (int i = 0; i < params.length; i++) {
                ps.setString(i + 1, params[i]);
            }
            ResultSet rs = ps.executeQuery();
            ps.close();

            List<Entity> results = new ArrayList<>();
            while (rs.next()) {
                Entity e = new Persona();
                e.setId(rs.getInt("id"));
                ((Persona) e).setNome(rs.getString("nome"));
                ((Persona) e).setCognome(rs.getString("cognome"));
                ((Persona) e).setDataNascita(rs.getDate("data_nascita"));
                results.add(e);
            }
            rs.close();

            return results;

        } catch (SQLException e1) {
            System.out.println("Controlla la query!");
            e1.printStackTrace();
            return null;
        } finally {
            database.closeConnection();
        }
    }

    @Override
    public List<Entity> readAll() {
        String query = "SELECT * FROM persone";

        return executeQuery01(query);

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
