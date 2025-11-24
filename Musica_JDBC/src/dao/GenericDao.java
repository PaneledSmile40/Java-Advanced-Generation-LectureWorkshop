package dao;

import java.util.List;

import entities.Entity;

//interface GenericDao<T extends Entity>
public interface GenericDao<T extends Entity> {

    // firme metodi crud
    Integer addEntity(T e);// aggiunge una entità

    List<T> readAll();// trova tutte le entità

    void update(T e);// aggiorna una entità

    void delete(Integer id);// elimina per id

    Entity findById(Integer id);// trova una entità per id oppure torna null
    // List<T> findBy(String property,Object value);//ricerca per campo

}
