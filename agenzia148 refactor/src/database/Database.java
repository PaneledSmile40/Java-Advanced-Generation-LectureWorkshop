package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/*
 * questa sarà la classe che si occuperà di gestire il collegamento con il DB
 * 
 * 1) aggiungere il connector alle referenced libraries che trovate in JAVA PROJECT
 * 
 * 2) mi servono 3 proprieta per accedere al collegamento:
 * user, password e il percorso db
 * per il percorso viene diviso in tre parti:
 * - la prima parte : su mysql fate tasto dx su local instance
 *      ->copy JDBC Connection String to clipbord
 *      -> otteniamo "jdbc:mysql://localhost:3306/"
 *          e incollate nella proprieta "porta"
 * - la seconda parte è il nome del database
 * - la terza parte è la stringa "?useSSL=false&serverTimezone=UTC"
 *          che salviamo nella proprieta "timezone"
 * 
 * 3) creo proprieta connection e importo import java.sql.Connection;
 * 
 * 4) all'interno del costruttore:
 * - vado a chiamare la classe driver presente nel connettore
 * - valorizzo la connessione attraverso il metodo getConnection()
 *      importando import java.sql.DriverManager;
 *  
 */
public abstract class Database implements IDao{

    private final String user = "root";
    private final String password = "root";
    // percorso = porta + timezone
    private final String porta = "jdbc:mysql://localhost:3306/";
    private final String timezone = "?useSSL=false&serverTimezone=UTC";

    private Connection cn;

    public Database(String nomeDB){

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            cn = DriverManager.getConnection(porta + nomeDB + timezone, user, password);
        } catch (ClassNotFoundException e) {
            System.err.println("Classe Driver per la connessione non trovata");
            e.printStackTrace();
        } catch(SQLException e){
            System.err.println("Impossibile connettersi al db " + nomeDB);
            e.printStackTrace();
        }
    }

    public Connection getConnection() {
        return this.cn;
    }

    public void chiudiConnessione(){
        try {
            if(cn != null)
                cn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void chiudiItem(PreparedStatement ps, ResultSet rs){
        try {
            if(ps!= null) ps.close();
            if(rs!= null) rs.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Map<String,String>> rows(String query, String... params){
        List<Map<String,String>> ris = new ArrayList<>();
        PreparedStatement ps = null;
        ResultSet rs = null;

        try{
            ps = cn.prepareStatement(query);

            for(int i = 0; i < params.length; i++ ){
                ps.setString(i+1, params[i]);
            }

            rs = ps.executeQuery();

            int nColonne = rs.getMetaData().getColumnCount();
            while(rs.next()){
                Map<String,String> mappa = new HashMap<>();
                for(int i = 1; i<=nColonne; i++ ){
                    String chiave = rs.getMetaData().getColumnLabel(i);
                    String valore = rs.getString(chiave); // oppure rs.getString(i); perchè c'è overload di getString()
                    mappa.put(chiave,valore);
                }
                ris.add(mappa);
            }

        }
        catch(SQLException e){
            e.printStackTrace();
        }
        finally{
            chiudiItem(ps, rs);
        }
        return ris;
    }

    public Map<String,String> row(String query, String... params){
        Map<String,String> ris = rows(query, params).get(0);
        return ris;
    }

    public boolean update(String query, String... params){
        PreparedStatement ps = null;

        try{
            ps = cn.prepareStatement(query);
            for(int i = 0; i< params.length; i++){
                ps.setString(i+1, params[i]);
            }
            ps.executeUpdate();
            return true;
        }
        catch(SQLException e){
            e.printStackTrace();
            return false;
        }
        finally{
            chiudiItem(ps, null);
        }
    }






}
