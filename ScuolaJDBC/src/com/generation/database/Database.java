package com.generation.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

//scopo di questa è connettersi ad uno schema del server SQL
//avrà le informazioni per creare la connessione e accedere ai dati del server
//porta del server,credenziali,indirizzo ip, nome dello schema
//PreparedStatament,ResultSet 
//avrà dei metodi che permetto l'apertura e la chiusura della connessione
//
public class Database {

    private String user;
    private String password;
    private String percorso; 
    private Connection connection;

    
    private static String driver = "com.mysql.cj.jdbc.Driver"; 

    //costruttore
    public Database(String nomeSchema){
        this.user = "root";
        this.password = "root";
        //assegnare a percorso un valore
        setPercorso(nomeSchema);
    }

    public void setPercorso(String nomeSchema) {
        String timezone = "?useSSL=false&serverTimezone=UTC"; 
        String url = "jdbc:mysql://localhost:3306/";
        this.percorso = url + nomeSchema + timezone;
    }
    

    public Connection getConnection() {
        return connection;
    }

    //metodo di apertura della connessione
    public void openConnection(){

        try {
            Class.forName(driver);
            connection = DriverManager.getConnection(percorso, user, password);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            System.out.println("classe Driver non trovata, controllare il percorso del driver e di aver aggiunto la libreria al progetto"+
            ", cioè controllare che ci sia il connettore in formato jar");
        }catch(SQLException e){
            System.out.println(e.getMessage());
            System.out.println("controlla l'url/percorso(timezione/url/porta) e controlla le credenziali(user e password)");
        }catch(Exception e){
            System.out.println("errore: " + e.getMessage());
        }
    }

    //metodo di chiusura della connessione
    public void closeConnection(){
        try {
            connection.close();
        } catch (SQLException e) {
            System.out.println("errore nella chiusura della connessione: " + e.getMessage());
        }
    }

    //metodo che invia le DQL, le query e salva la risposta del server(SELECT)
    //metodo che invia le DML(INSERT-UPDATE-DELETE)


}
