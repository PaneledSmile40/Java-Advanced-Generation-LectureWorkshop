package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {

    protected static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    protected static final String URL = "jdbc:mysql://localhost:3306/agenzia148?useSSL=false&useTimezone=true&serverTimezone=UTC";
    protected static final String USER = "root";
    protected static final String PASSWORD = "root";
    protected Connection connection;

    public void openConnection() {

        try {
            Class.forName(DRIVER);
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            System.out.println(
                    "classe Driver non trovata, controllare il percorso del driver e di aver aggiunto la libreria al progetto");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            System.out.println(
                    "controlla l'url(timezione/url/porta) e controlla le credenziali(user e password)");
        } catch (Exception e) {
            System.out.println("errore: " + e.getMessage());
        }
    }

    public void closeConnection() {
        try {
            connection.close();
        } catch (SQLException e) {
            System.out.println("errore nella chiusura della connessione: " + e.getMessage());
        }
    }

}
