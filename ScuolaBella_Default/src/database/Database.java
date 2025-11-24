package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {

    private String username;
    private String password;
    private String percorso;

    private Connection connection;

    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    public Database(String nomeDB) {
        this.username = "root";
        this.password = "root";
        this.setPercorso(nomeDB);
    }

    private void setPercorso(String nomeDB){
        String url = "jdbc:mysql://localhost:3306/";
        String timezone = "?useSSL=false&serverTimezone=UTC";
        this.percorso = url + nomeDB + timezone; // url + nomeDB + timezone
    }

    public Connection getConnection(){
        return connection;
    }

    public void openConnection(){

        try{
            Class.forName(DRIVER);
            connection = DriverManager.getConnection(percorso, username, password);
        } catch (ClassNotFoundException e1){
            System.out.println("Errore: classe Driver non trovata!");
            e1.printStackTrace();
        } catch (SQLException e2){
            System.out.println("Errore: connesione non riuscita!");
            e2.printStackTrace();
        } catch (Exception e){
            System.out.println("Errore: classe Driver non trovata!");
            e.printStackTrace();
        }

    }

    public void closeConnection(){
        try{
            connection.close();
        } catch (SQLException e){
            System.out.println("Impossibile chiudere la connessione");
            e.printStackTrace();
        }
    }

    
    
}
