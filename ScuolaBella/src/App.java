import com.generation.dao.IDao;
import com.generation.dao.PersonaDAO;

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        IDao s = new PersonaDAO();

        // Scanner sc = new Scanner(System.in);
        // System.out.println("Inserisci nome dello studente da cancellare: ");
        // String nome = sc.nextLine();
        // System.out.println("Inserisci cognome dello studente da cancellare: ");
        // String cognome = sc.nextLine();
        // System.out.println("Studente " + nome + " " + cognome + (s.delete(nome,
        // cognome) ? " cancellato" : " non trovato"));

        // sc.close();

        // System.out.println("Dipendente cancellato: " + s.delete(3));
        // Entity e = s.listaPersone().get(0);
        // if(e instanceof Studente st){
        // st.setDataNascita("1968-07-03");
        // }

        // System.out.println("Studente, aggiornata età " + s.update(e));

        // System.out.println(s.listaPersone());

        // Entity e2 = new Studente(0, "pippo", "pluto", "1968-07-03", "marrone", 0.0);
        // System.out.println("Aggiunto lo Studente " + e2.toString() + "\n" +
        // s.add(e2));

    }
}
