package main;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import database.DaoViaggi;
import database.IDao;
import entities.Entity;
import entities.Viaggio;
import factory.Factory;

/*
                esercizio

 * 1) RIFATTORIZZARE DAO PASSEGGERI CON SINGLETON, MAPPE, FACTORY
 * 2) STESSA COSA CON DAO AEROPLANI DA ZERO (CREANDO MODELLO E TABELLA CORRISPONDENTI)
 *    [magari creare anche la colonna/proprieta dataProssimaManutenzione
 *          per esercitarsi con il tipo java.sql.Date (vedi progetto "Factory")]
 * 3) NEL MAIN CREARE UN MENU INTERATTIVO DA CUI SIA POSSIABILE INTERAGIRE COL DB
 *          
 */

public class Main {
    public static void main(String[] args) {

        IDao daoV = DaoViaggi.getInstance();

                //      READ
        // proviamo prima di tutto i metodi di lettura: le read()
        System.out.println("leggiamo il record con id 2:");
        System.out.println(daoV.read(2));

        System.out.println("----------\nProviamo a leggere tutti i record della tabella:");
        for(Entity e : daoV.read())
            System.out.println((Viaggio) e);

            // ricevo dall'esterno una mappa o una entity da passare ai metodi CUD

                //      CREATE
        System.out.println("-----\nProviamo a inserire un nuovo record: ");
        Map<String,String> mappaViaggio = new HashMap<>();
        mappaViaggio.put("id", "-3"); // questo comando non serve a niente
        mappaViaggio.put("destinazione", "Maracaibo");
        mappaViaggio.put("biglietto", "976");

        Viaggio viaggio = Factory.makeViaggio(mappaViaggio);
        // in questo non ho bisogno di passare un valore per l'id che sia corretto
        // questo perchè il metodo create non sfrutta l'informazione dell'id (ma sfrutta l'autoincrement)
        daoV.create(viaggio);
        for(Entity e : daoV.read())
            System.out.println((Viaggio) e);

            
            //          UPDATE
        Map<String,String> mappaViaggio2 = new HashMap<>();
        mappaViaggio2.put("id", "4");
        mappaViaggio2.put("destinazione", "a digerire");
        mappaViaggio2.put("biglietto", "22");  
        Viaggio viaggio2 = Factory.makeViaggio(mappaViaggio2);
        System.out.println("---------\nProviamo a eseguire un update del record con id 4:");
        daoV.update(viaggio2);
        for(Entity e : daoV.read())
            System.out.println((Viaggio) e);

            //      DELETE
        System.out.println("----------------\nProviamo a eseguire una delete");
        daoV.delete(1);
        for(Entity e : daoV.read())
            System.out.println((Viaggio) e);

            System.out.println("---------------------");
        Scanner tastiera = new Scanner(System.in);
        System.out.println("Inserisci una destinazione da cercare:");
        String destinazioneInput = tastiera.nextLine();

            // attenzione daoV l'abbiamo dichiarato utilizzando il tipo formale IDao
        // quindi possiamo utilizzare solo i metodi presenti nell'idao
        // per cui non posso fare la chiamata qui sotto:
        // daoV.readPerDestinazione(destinazioneInput);

        // per poter chiamare il metodo readPerDestinazione() dovrò castare
        List<Entity> appoggio = ((DaoViaggi) daoV).readPerDestinazione(destinazioneInput);
        String ris = "Ecco l'elenco dei viaggi con destinazione " + destinazioneInput;
        for(Entity e : appoggio)
            ris += "\n" + ((Viaggio)e).toString();  // concateno tutti i viaggi all'elenco ris
        if (appoggio.isEmpty())
            ris = "Non ci sono viaggi con destinazione " + destinazioneInput;
        System.out.println(ris);
        tastiera.close();



        // chiudo la connessione
        ((DaoViaggi)daoV).chiudiConnessione();

    }

}