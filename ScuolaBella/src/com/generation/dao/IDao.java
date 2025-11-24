package com.generation.dao;

import com.generation.database.Database;
import com.generation.entities.Entity;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public interface IDao {

    boolean add(Entity e);

    boolean update(Entity e);

    boolean delete(Integer id);

    List<Entity> readAll();

    default public boolean executeUpdate(Database database, String query, String... params) {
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
            System.out.println("Problema nell'executeUpdate di IDao");
            e1.printStackTrace();
            return false;
        } finally {
            database.closeConnection();
        }
    }

    // TODO DA SISTEMARE
    default public List<Map<String, String>> executeQuery(Database database, String query, String... params) {
        database.openConnection();
        List<Map<String, String>> queryResuList = new ArrayList<>();

        try {
            PreparedStatement ps = database.getConnection().prepareStatement(query);
            for (int i = 0; i < params.length; i++) {
                ps.setString(i + 1, params[i]);
            }
            ResultSet rs = ps.executeQuery();
            ps.close();

            while (rs.next()) {
                Map<String, String> row = new TreeMap<String, String>();
                for (int i = 1; i <= rs.getMetaData().getColumnCount(); i++) {
                    row.put(rs.getMetaData().getColumnLabel(i), rs.getString(i));
                }
                queryResuList.add(row);
            }
            rs.close();

        } catch (SQLException e1) {
            System.out.println("Problema nell'executeQuery di IDao");
            e1.printStackTrace();
        } finally {
            database.closeConnection();
        }

        return queryResuList;
    }
}
