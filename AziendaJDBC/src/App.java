import com.generation.dao.DipendenteDao;
import com.generation.dao.IDao;
import com.generation.entities.Dipendente;
import com.generation.entities.Entity;

public class App {
    public static void main(String[] args) throws Exception {

        IDao d = new DipendenteDao();

        // System.out.println("Dipendente cancellato: " + d.delete(3));
        Entity e = d.listaPersone().get(0);
        if (e instanceof Dipendente dp) {
            dp.setEta(57);
        }

        System.out.println("Dipendente 1, aggiornata età " + d.update(e));

        System.out.println(d.listaPersone());

        Entity e2 = new Dipendente(0, "pippo", "pluto", 21);
        System.out.println("Aggiunto il dipendente " + e2.toString() + "\n" + d.add(e2));
    }
}
