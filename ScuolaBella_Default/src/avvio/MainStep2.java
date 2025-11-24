package avvio;

import java.sql.Date;

import database.IDao;
import database.PersonaDao;
import database.PersonaDaoStep2;
import entities.Entity;
import entities.Persona;

public class MainStep2 {
    public static void main(String[] args) throws Exception {
        IDao dao = new PersonaDaoStep2();

        // provo a leggere la tabella persone
        System.out.println("lista prima delle DML:\n" + dao.elenco());

        // provo ad aggiungere una persona (l'id non mi interessa)
        Entity p1 = new Persona(0, "Davide","Boschetto", Date.valueOf("1996-05-08"));
        dao.add(p1);

        // provo a modificare una persona
        Entity p2 = new Persona(20, "Niccolò","Vannoni", Date.valueOf("1998-12-02"));
        dao.update(p2);

        // provo ad eliminare una persona
        dao.delete(19);

        // facciamo un'altra readAll() per controllare gli inserimenti
        System.out.println("lista dopo le DML:\n" + dao.elenco());

        System.out.println("\n\npersona con id 5: " + dao.findById(5));
    }
}
