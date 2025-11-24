package com.generation.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {

    private String user;
    private String password;
    private String percorso;
    private Connection connection;

    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    public Database(String user, String password, String percorso) {
        this.user = user;
        this.password = password;
        this.percorso = percorso;
    }

    public Database(String percorso) {
        this.user = "root";
        this.password = "root";
        this.percorso = percorso;
    }

    public void setPercorso() {
        String timezone = "?useSSL=false&serverTimezone=UTC";
        String url = "jdbc:mysql://localhost:3306/";
        String nomeschema = "";
        this.percorso = url + nomeschema + timezone;
    }

    public Connection getConnection() {
        return connection;
    }

    // metodo di apertura della connessione
    public void openConnection() {

        try {
            Class.forName(DRIVER);
            connection = DriverManager.getConnection(percorso, user, password);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            System.out.println(
                    "classe Driver non trovata, controllare il percorso del driver e di aver aggiunto la libreria al progetto");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            System.out.println(
                    "controlla l'url/percorso(timezione/url/porta) e controlla le credenziali(user e password)");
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
