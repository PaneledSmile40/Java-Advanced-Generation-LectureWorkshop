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
    private String percorso; //percorso o url per arrivare al server di MySQL; porta del server, nome schema
    //dipendenza-> alla classe database serve un oggetto di tipo Connection
    //i suoi metodi e proprietà per funzionare
    //serve per gestire la connessione tra server e applicazione Java
    private Connection connection;

    //driver per aprire la connessione
    //che un oggetto di una classe della libreria
    //ci salviamo in questa proprietà il percorso per arrivare alla classe
    private static String driver = "com.mysql.cj.jdbc.Driver"; 

    //costruttore
    public Database(String nomeSchema){
        this.user = "root";
        this.password = "root";
        //assegnare a percorso un valore
        setPercorso(nomeSchema);
    }

    public void setPercorso(String nomeSchema) {
        String timezone = "?useSSL=false&serverTimezone=UTC"; //tempo universale
        //jdbc:mysql: -> indico che utilizzo un protocollo che fa uso della libreria jdbc
        ////localhost:3306/ -> 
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
            //provo ad prire la connessione, cioè provo a creare un oggetto di tipo Connection
            //se la riga 50 va a buon fine significa che ho una connessione, ioè ho creato quel ponte tra server e client/java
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
