package dao;

import java.util.List;

import contracts.IDAO;
import entities.Entity;
import entities.Viaggio;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ViaggioDAO extends Database implements IDAO {

    public ViaggioDAO() {
        super();
    }

    @Override
    public List<Entity> read() {
        List<Entity> ris = new ArrayList<>();
        String query = "SELECT * FROM viaggi";
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            openConnection();
            ps = connection.prepareStatement(query);
            rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String destinazione = rs.getString("destinazione");
                Double biglietto = rs.getDouble("biglietto");
                Viaggio v = new Viaggio(id, destinazione, biglietto);
                ris.add(v);
            }
        } catch (Exception ex) {
            ex.printStackTrace();

        } finally {
            try {
                if (rs != null)
                    rs.close();
                if (ps != null)
                    ps.close();
                closeConnection();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        return ris;
    }

    @Override
    public boolean create(Entity e) {
        String query = "INSERT INTO viaggi(destinazione,biglietto) VALUES(?,?)";
        PreparedStatement ps = null;
        int rowsAffected = 0;

        try {
            Viaggio v = (Viaggio) e;
            openConnection();
            ps = connection.prepareStatement(query);
            ps.setString(1, v.getDestinazione());
            ps.setDouble(2, v.getBiglietto());
            rowsAffected = ps.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            try {
                if (ps != null)
                    ps.close();
                closeConnection();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        return rowsAffected > 0;
    }

    @Override
    public boolean update(Entity e) {
        String query = "UPDATE viaggi SET destinazione=?, biglietto=? WHERE id=?";
        PreparedStatement ps = null;
        int rowsAffected = 0;

        try {
            Viaggio v = (Viaggio) e;
            openConnection();
            ps = connection.prepareStatement(query);
            ps.setString(1, v.getDestinazione());
            ps.setDouble(2, v.getBiglietto());
            ps.setInt(3, v.getId());
            rowsAffected = ps.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            try {
                if (ps != null)
                    ps.close();
                closeConnection();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
        return rowsAffected > 0;
    }

    @Override
    public boolean delete(int id) {
        String query = "DELETE FROM viaggi WHERE id=?";
        PreparedStatement ps = null;
        int rowsAffected = 0;

        try {
            openConnection();
            ps = connection.prepareStatement(query);
            ps.setInt(1, id);
            rowsAffected = ps.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            try {
                if (ps != null)
                    ps.close();
                closeConnection();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        return rowsAffected > 0;
    }

    public boolean delete(Entity e) {
        String query = "DELETE FROM viaggi WHERE destinazione = ? AND biglietto = ? AND  id > 0";
        PreparedStatement ps = null;
        int rowsAffected = 0;

        try {
            Viaggio v = (Viaggio) e;
            openConnection();
            ps = connection.prepareStatement(query);
            ps.setString(1, v.getDestinazione());
            ps.setDouble(2, v.getBiglietto());
            rowsAffected = ps.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            try {
                if (ps != null)
                    ps.close();
                closeConnection();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

        return rowsAffected > 0;
    }
}
