package database;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import entities.Entity;
import entities.Viaggio;
import factory.Factory;

/*
 * DAO  ---->   Data Accass Object

 * questa sarà la classe che si occuperà di interagire con la relativa tabella
 * e conterrà i metodi CRUD
 */

public class DaoViaggi extends Database{

    //  SINGLETON
    // 1 PASSO
    private static DaoViaggi instance;

    // 2 PASSO
    // costruttore PRIVATO
    private DaoViaggi(){
        super("agenzia127");
    }

    // 3 PASSO
    public static DaoViaggi getInstance(){
        if(instance == null){
            instance = new DaoViaggi();
        }
        return instance;
    }

    
    /*
            metodi CRUD

    insert  ->  Create()
    select  ->  Read()
    update  ->  Update()
    delete  ->  Delete()
     */

         /*
     * abbiamo bisogno di altre due copmponenti per poter interagire con il database:
     * import java.sql.PreparedStatement;
     * import java.sql.ResultSet;
     * 
    // Connection          viene ereditato dalla classe Database
    //
    // PreparedStatement    mi serve per preparare il comando SQL da eseguire a DB
    //                          settiamo i paramentri del comando stesso 
    //                          2 metodi per eseguire il comando: 
    //                              [DQL] executeQuery()    per le select(read), in cui mi aspetto
                                                            un resultSet di ritorno
    //                              [DML] executeUpdate() per insert(create)/update/delete
    // ResultSet            mi serve per salvare i dati prodotti dal DB tramite una select
    //                          dobbiamo ciclare sul risultato, potrebbero tornarci piu' record
    //                              while(rs.next()), il metodo .next() mi serve per avviare la lettura dei dati
    //                          abbiamo dei get per prendere da ogni colonna i dati che ci servono
    //                              i metodi get hanno bisogno del nome della colonna, per sapere che dato prendere
     */




    // R  ->  Read

    // vogliamo scrivere un metodo che restituisca tutti i dati all'interno dalla tabella viaggi
    //      select * from viaggi
    // attenzione devo essere sicuroi che la query sia corretta quindi (ove possibile)
    // la provo su sql e poi la copioincollo qui

    // main() -> read() -> rows() -> read() con Factory.make() -> main()
    // dove la metto la factory?
    public List<Entity> read(){
        List<Entity> ris = new ArrayList<>();

        // attraverso il metodo rows() mi faccio dare una lista di mappe
        List<Map<String,String>> listaMappe = new ArrayList<>();
        String query = "select * from viaggi;";
        listaMappe = rows(query);

        // attraverso Factory trasformo ognuna delle mappe in una Entity
        for(Map<String,String> m : listaMappe){
            Entity e = Factory.makeViaggio(m);
            ris.add(e);
        }
        return ris;
    }


    // vogliamo scrivere un metodo che restituisca tutti i dati all'interno dalla tabella viaggi
    //      select * from viaggi where id = ?

    // main() -> read() -> row() -> rows() -> row() -> read() con Factory.make() -> main()
    public Entity read(int id){
        String query = "select * from viaggi where id = ?;";  // ?  è un placeholder
        // due modi per trasformare da intero(o altri tipi primitivi o anche oggetti) a String
        // Map<String,String> ris = row(query,id+"");
        Map<String,String> mappa = row(query,String.valueOf(id));
        Entity e = Factory.makeViaggio(mappa);
        return e;
    }




    // C -> Create
    //  insert into viaggi (destinazione,biglietto) values (?,?)
    // FACCIO OVERLOAD così posso passare una mappa o un oggetto
    // ma per ora commento i metodi che prendono mappe in ingresso
    /*
    public boolean create(Map<String,String> mappa){
        String query ="insert into viaggi (destinazione,biglietto) values (?,?);";
        return update(query, mappa.get("destinazione"), mappa.get("biglietto"));
    }
    */
        

    public boolean create(Entity e){
        String query ="insert into viaggi (destinazione,biglietto) values (?,?);";
        return update(query, ((Viaggio)e).getDestinazione(), ""+((Viaggio)e).getBiglietto());
    }


    // U -> Update
    //  update viaggi set destinazione = ?, biglietto = ? where id = ?
    /*
    public boolean update(Map<String,String> mappa){
        String query = "update viaggi set destinazione = ?, biglietto = ? where id = ?;";
        return update(query, mappa.get("destinazione"),mappa.get("biglietto"),mappa.get("id"));
    }
        */

    public boolean update(Entity e){
        String query = "update viaggi set destinazione = ?, biglietto = ? where id = ?;";
        return update(query, ((Viaggio)e).getDestinazione(),""+((Viaggio)e).getBiglietto(), ""+e.getId());
    }



    // D -> Delete
    // delete from viaggi where id = ?
    public boolean delete(int id){
        String query = "delete from viaggi where id = ?;";
        return update(query,id+"");
    }

    

    // ricerca di un viaggio per destinazione, che non è una PK(primary key)
    // quindi mi aspetto piu di un record --> lista
    public List<Entity> readPerDestinazione(String destinazione){
        List<Entity> ris = new ArrayList<>();
        List<Map<String,String>> listaMappe = new ArrayList<>();
        String query = "select * from viaggi where destinazione = ?;";
        listaMappe = rows(query, destinazione);
        for(Map<String,String> m : listaMappe){
            Entity e = Factory.makeViaggio(m);
            ris.add(e);
        }

        // attenzione il controllo qui sotto conviene farlo nel main
        // if(listRis.isEmpty())
        //    System.out.println("Attenzione, non ci sono viaggi con destinazione " + destinazione);

        return ris;
    }

}
