package com.generation.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.generation.database.Database;
import com.generation.entities.Dipendente;
import com.generation.entities.Entity;

public class DipendenteDao implements IDao {

    // attributi
    // servirà un oggetto di tipo Database per poter aprire e chiudere la
    // connessione ogni volta
    // che il dao deve un'operazione
    private Database db;

    public DipendenteDao() {
        this.db = new Database("esempio_self");
    }

    // questo metodo permette di fare una insert nella tabella dipendenti
    @Override
    public boolean add(Entity e) {
        // apro la connessione
        db.openConnection();
        // a questo punto posso inviare l'istruzione necessaria al db
        // scrivo l'istruzione con dei placeholder al posto dei valori specifici
        String insert = "INSERT INTO dipendenti (nome,cognome,eta) VALUES(?,?,?)";
        int righeInfluenzate = 0;
        // creo l'oggetto di tipo PreparedStatement per fargli controllare, settare e
        // inviare la query al server
        try {
            PreparedStatement ps = db.getConnection().prepareStatement(insert);

            if (e instanceof Dipendente d) {
                // scambi i pleceholder con i valori degli attributi dell'oggetto d
                ps.setString(1, d.getNome());
                ps.setString(2, d.getCognome());
                ps.setInt(3, d.getEta());
                // ps.setString(4, d.getNome()); sintassi corretta, a runtime l'indice 4 non
                // esiste -> errore

                // invio l'istruzione
                righeInfluenzate = ps.executeUpdate();
            }
            ps.close();
        } catch (SQLException e1) {
            System.out.println("catch nel metodo add i{n DipendentiDao: " + e1.getMessage());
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
        String select = "SELECT * FROM dipendenti";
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
                // Dipendente(Integer id, String nome, String cognome, Integer eta)
                Entity e = new Dipendente(
                        rs.getInt(1),
                        rs.getString("nome"),
                        rs.getString(3),
                        rs.getInt("eta"));

                // salvo l'oggetto nella lista
                lista.add(e);
            }
            ps.close();
            rs.close();
        } catch (SQLException e) {
            System.out.println("catch del metodo read in DipendentiDao " + e.getMessage());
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
        String insert = "UPDATE dipendenti SET nome = ?, cognome = ?,eta = ? WHERE" +
                " id = ?";
        int righeInfluenzate = 0;
        // creo l'oggetto di tipo PreparedStatement per fargli controllare, settare e
        // inviare la query al server
        try {
            PreparedStatement ps = db.getConnection().prepareStatement(insert);

            if (e instanceof Dipendente d) {
                // scambi i pleceholder con i valori degli attributi dell'oggetto d
                ps.setString(1, d.getNome());
                ps.setString(2, d.getCognome());
                ps.setInt(3, d.getEta());
                ps.setInt(4, d.getId());

                // invio l'istruzione
                righeInfluenzate = ps.executeUpdate();
            }
            ps.close();
        } catch (SQLException e1) {
            System.out.println("catch nel metodo update i{n DipendentiDao: " + e1.getMessage());
        } finally {
            // chiudo la connessione
            db.closeConnection();
        }
        return righeInfluenzate > 0;
    }

    @Override
    public boolean delete(Integer id) {
        db.openConnection();
        // String delete = "DELETE FROM dipendenti WHERE id=" + id;
        String delete = "DELETE FROM dipendenti WHERE id = ?";
        int righe = 0;
        try {
            PreparedStatement ps = db.getConnection().prepareStatement(delete);
            ps.setInt(1, id);
            // invio al server il comdando DML
            righe = ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
            System.out.println("catch del metodo delete in DipendentiDao: " + e.getMessage());
        } finally {
            db.closeConnection();
        }
        return righe > 0;
    }

    @Override
    public boolean delete(String nome, String cognome) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    }

}
