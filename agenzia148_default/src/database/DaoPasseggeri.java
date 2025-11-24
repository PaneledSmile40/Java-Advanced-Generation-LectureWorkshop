package database;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import entities.Entity;
import entities.Passeggero;
import factory.Factory;


public class DaoPasseggeri extends Database{

    private static DaoPasseggeri instance;

    private DaoPasseggeri(){
        super("agenzia127");
    }

    public static DaoPasseggeri getInstance(){
        if(instance == null){
            instance = new DaoPasseggeri();
        }
        return instance;
    }


    //              C   R   U   D

    // ReadAll
    public List<Entity> read(){
        List<Entity> listaOggetti = new ArrayList<>();
        String query = "select * from passeggeri";

        List<Map<String, String>> listaMappe = rows(query);

        for(Map<String, String> mappa : listaMappe){
            listaOggetti.add(Factory.makePasseggero(mappa));
        }
        
        return listaOggetti;
    }

    public Entity read(int id){
        Entity oggetto = null;
        String query = "select * from passeggeri where id = ?;";

        Map<String,String> mappa = row(query, String.valueOf(id));

        oggetto = Factory.makePasseggero(mappa);

        return oggetto;

    }


    // insert into passeggeri (nominativo, eta) values(?,?);
    public boolean create(Entity e){
        String query = "insert into passeggeri (nominativo, eta) values(?,?)";
        return update(query,    ((Passeggero)e).getNominativo(),    String.valueOf( ((Passeggero)e).getEta()));
    }


    public boolean update(Entity e){
        String query = "update passeggeri set nominativo = ?, eta =? where id =?;";
        
        return update(query,     ((Passeggero)e).getNominativo(),    String.valueOf( ((Passeggero)e).getEta()),
                                String.valueOf(e.getId()));

    }



    public boolean delete(int id){
        String query = "delete from passeggeri where id = ?;";
        return update(query, String.valueOf(id));
        
    }



    // metodo mediaEta che non possiede una query...
    // ha senso implementarlo nel dao?? 
    public double mediaEtaSenzaQuery(){
        List<Entity> lista = read();
        double sommaEta = 0;
        for(Entity e : lista){
            sommaEta += ((Passeggero)e).getEta();
        }
        return sommaEta/lista.size();
        // invece di lista.size posso utilizzare il metodo di default dell'IDao contaElementi()
        // return sommaEta/contaElementi();
    }

    public double mediaEta(){
        String query = "select avg(passeggeri.eta) as media from passeggeri;";
        Map<String,String> mappa = row(query);
        double media = Double.parseDouble(mappa.get("media"));

        return media;
    }

    

    
}
