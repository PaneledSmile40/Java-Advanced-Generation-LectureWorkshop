package com.generation.dao;

import java.util.List;

import com.generation.entities.Entity;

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
}
