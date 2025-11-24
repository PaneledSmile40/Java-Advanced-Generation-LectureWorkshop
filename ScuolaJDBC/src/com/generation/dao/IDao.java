package com.generation.dao;

import com.generation.entities.Entity;
import java.util.List;

//interfaccia che definisce quali metodi le classi dao devono avere
//nello specifico obbligano le classi dao ad avere i metodi CRUD
public interface IDao {

    //poi posso usare un elemento geenrico per ora uso il tipo della classe padre
    boolean add(Entity e);//CREATE cioè INSERT
    //READ -> leggo i dati dalla tabella dipendenti
    List<Entity> listaPersone();
    //UPDATE -> aggiorno una enità
    boolean update(Entity e);
    //DELETE
    boolean delete(Integer id);
    boolean delete(String nome, String cognome);
    // TODO Entity action(String nome, String cognome); usare questo metodo come getter per poi eseguire le operazioni di delete update
}
