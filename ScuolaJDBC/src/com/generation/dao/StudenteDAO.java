package com.generation.dao;

import com.generation.database.Database;
import com.generation.entities.Entity;
import com.generation.entities.Studente;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudenteDAO implements IDao {

    
    private Database db;

    public StudenteDAO() {
        this.db = new Database("scuola_nuova");
    }

    // questo metodo permette di fare una insert nella tabella studenti
    @Override
    public boolean add(Entity e) {
        // apro la connessione
        db.openConnection();
        // a questo punto posso inviare l'istruzione necessaria al db
        // scrivo l'istruzione con dei placeholder al posto dei valori specifici
        String insert = "INSERT INTO studenti (nome,cognome,data_nascita,colore,altezza) VALUES(?,?,?,?,?)";
        int righeInfluenzate = 0;
        // creo l'oggetto di tipo PreparedStatement per fargli controllare, settare e
        // inviare la query al server
        try {
            PreparedStatement ps = db.getConnection().prepareStatement(insert);

            if (e instanceof Studente s) {
                // scambi i pleceholder con i valori degli attributi dell'oggetto d
                ps.setString(1, s.getNome());
                ps.setString(2, s.getCognome());
                ps.setString(3, s.getDataNascita());
                ps.setString(4, s.getColore());
                ps.setDouble(5, s.getAltezza());
                // esiste -> errore

                // invio l'istruzione
                righeInfluenzate = ps.executeUpdate();
            }
            ps.close();
        } catch (SQLException e1) {
            System.out.println("catch nel metodo add i{n StudentiDAO: " + e1.getMessage());
        } finally {
            // chiudo la connessione
            db.closeConnection();
        }
        return righeInfluenzate > 0;
    }

    // ORM -> da entità a oggetto
    @Override
    public List<Entity> listaPersone() {
        db.openConnection();
        // imposto la query
        String select = "SELECT * FROM studenti";
        List<Entity> lista = new ArrayList<>();

        try {
            PreparedStatement ps = db.getConnection().prepareStatement(select);
            // chiedo al ps di eseguire la query
            // il metodo executeQuery esegue una DQL
            // quindi restituisce una tabella
            // che in Java viene salavat in un oggetto di tipo ResultSet, oggetto che
            // permette
            // di salvare elementi in formato tabella
            ResultSet rs = ps.executeQuery();
            // ResultSet =
            // |id | nome | cognome | eta|
            // 1 | mario | Rossi | 35 |
            // 2 | luigi | Verdi | 23 |

            // per ogni riga/record della tabella salvata nel resultset creo un oggetto e lo
            // salvo in una lista
            while (rs.next()) {// scorro ogni record, ogni riga
                // Studente(Integer id, String nome, String cognome, Integer eta)
                Entity e = new Studente(
                        rs.getInt(1),
                        rs.getString("nome"),
                        rs.getString(3),
                        rs.getString("data_nascita"),
                        rs.getString("colore"),
                        rs.getDouble("altezza"));

                // salvo l'oggetto nella lista
                lista.add(e);
            }
            ps.close();
            rs.close();
        } catch (SQLException e) {
            System.out.println("catch del metodo read in StudentiDao " + e.getMessage());
        } finally {
            db.closeConnection();
        }
        return lista;
    }

    public List<Entity> trovaPerNome(String nome) {
        db.openConnection();
        // imposto la query
        String select = "SELECT * FROM studenti WHERE nome = ?;";

        List<Entity> lista = new ArrayList<>();

        try {
            PreparedStatement ps = db.getConnection().prepareStatement(select);
            ps.setString(1, nome);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Entity e = new Studente(
                        rs.getInt(1),
                        rs.getString("nome"),
                        rs.getString(3),
                        rs.getString("data_nascita"),
                        rs.getString("colore"),
                        rs.getDouble("altezza"));

                // salvo l'oggetto nella lista
                lista.add(e);
            }
            ps.close();
            rs.close();
        } catch (SQLException e) {
            System.out.println("catch del metodo read in StudentiDao " + e.getMessage());
        } finally {
            db.closeConnection();
        }
        return lista;
    }

    @Override
    public boolean update(Entity e) {
        // apro la connessione
        db.openConnection();
        // a questo punto posso inviare l'istruzione necessaria al db
        // scrivo l'istruzione con dei placeholder al posto dei valori specifici
        String insert = "UPDATE studenti SET nome = ?, cognome = ?, data_nascita = ?,colore = ?, altezza = ? WHERE" +
                " id = ?";
        int righeInfluenzate = 0;
        // creo l'oggetto di tipo PreparedStatement per fargli controllare, settare e
        // inviare la query al server
        try {
            PreparedStatement ps = db.getConnection().prepareStatement(insert);

            if (e instanceof Studente s) {
                // scambi i pleceholder con i valori degli attributi dell'oggetto d
                ps.setString(1, s.getNome());
                ps.setString(2, s.getCognome());
                ps.setString(3, s.getDataNascita());
                ps.setString(4, s.getColore());
                ps.setDouble(5, s.getAltezza());
                ps.setInt(6, s.getId());

                // invio l'istruzione
                righeInfluenzate = ps.executeUpdate();
            }
            ps.close();
        } catch (SQLException e1) {
            System.out.println("catch nel metodo update i{n StudentiDao: " + e1.getMessage());
        } finally {
            // chiudo la connessione
            db.closeConnection();
        }
        return righeInfluenzate > 0;
    }

    @Override
    public boolean delete(Integer id) {
        db.openConnection();
        // String delete = "DELETE FROM studenti WHERE id=" + id;
        String delete = "DELETE FROM studenti WHERE id = ?";
        int righe = 0;
        try {
            PreparedStatement ps = db.getConnection().prepareStatement(delete);
            ps.setInt(1, id);
            // invio al server il comdando DML
            righe = ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
            System.out.println("catch del metodo delete in StudentiDao: " + e.getMessage());
        } finally {
            db.closeConnection();
        }
        return righe > 0;
    }

    @Override
    public boolean delete(String nome, String cognome) {
        db.openConnection();
        // String delete = "DELETE FROM studenti WHERE id=" + id;
        String delete = "DELETE FROM studenti WHERE nome = ? AND cognome = ? AND id > 0";
        int righe = 0;
        try {
            PreparedStatement ps = db.getConnection().prepareStatement(delete);
            ps.setString(1, nome);
            ps.setString(2, cognome);
            // invio al server il comdando DML
            righe = ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
            System.out.println("catch del metodo delete in StudentiDao: " + e.getMessage());
        } finally {
            db.closeConnection();
        }
        return righe > 0;
    }

}
