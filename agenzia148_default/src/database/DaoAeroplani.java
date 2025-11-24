package database;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import entities.Aeroplano;
import entities.Entity;
import factory.Factory;

public class DaoAeroplani extends Database{

    private static DaoAeroplani instance;

    private DaoAeroplani() {
        super("agenzia127");
    }

    public static DaoAeroplani getInstance(){
        if(instance == null){
            instance = new DaoAeroplani();
        }
        return instance;
    }

    @Override
    public List<Entity> read() {
        List<Entity> listaOggetti = new ArrayList<>();

        for(Map<String,String> mappa : rows("select * from aeroplani;")){
            listaOggetti.add(Factory.makeAeroplano(mappa));
        }

        return listaOggetti;

    }

    @Override
    public Entity read(int id) {
        return Factory.makeAeroplano(row("select * from aeroplani where id = ?;", String.valueOf(id)));
    }

    @Override
    public boolean delete(int id) {
        return update("delete from aeroplani where id = ?;", String.valueOf(id));
    }

    @Override
    public boolean create(Entity e) {
        return update("insert into aeroplani (compagnia, modello, dataProssimaManutenzione) values (?,?,?);",    
                                ((Aeroplano)e).getCompagnia(),
                                ((Aeroplano)e).getModello(),
                                String.valueOf(((Aeroplano)e).getDataProssimaManutenzione())                        
        );
    }

    @Override
    public boolean update(Entity e) {
        return update("update aeroplani set compagnia = ?, modello = ?, dataProssimaManutenzione = ? where id = ?;",    
                                ((Aeroplano)e).getCompagnia(),
                                ((Aeroplano)e).getModello(),
                                String.valueOf(((Aeroplano)e).getDataProssimaManutenzione()),
                                String.valueOf(e.getId())                        
        );
    }


    public List<Integer> giorniAllaProssimaManutenzione(){
        String query = "select datediff(dataProssimaManutenzione,now()) as giorniMancanti, id from aeroplani;";
        List<Integer> listaInteri = new ArrayList<>();
        List<Map<String,String>> listaMappe = rows(query);
        for(Map<String, String> mappa : listaMappe){
            listaInteri.add(Integer.parseInt(mappa.get("giorniMancanti")));
        }
        return listaInteri;
    }


    public Entity aereoDaManutenere(){
        String query = "select datediff(dataProssimaManutenzione,now()) as giorniMancanti, id from aeroplani order by giorniMancanti asc;";
        Map<String,String> mappa = row(query);
        // in commentato troviamo i passaggi da usare se mi sta antipatico row()
        // List<Map<String,String>> listaMappe = rows(query);

        int id = Integer.parseInt(mappa.get("id"));
        // id = Integer.parseInt(listaMappe.get(0).get("id"));

        Entity e = read(id);

        return e;
    }



}
