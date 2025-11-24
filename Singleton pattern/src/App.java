import modelli.Persona;

public class App {
    public static void main(String[] args) throws Exception {
        //   PROBLEMA:
        // ci siamo chiesti se fosse possibile ridurre la quantita di istanze che andfiamo a creare nel main
        //  nel momento in cui utilizziamo i DAO per effettuare la connessione a db

        // PATTERN: architettura, struttura che noi attribuiamo al nostro programma per ottenere un determinato risultato.
        //  utilizzeremo il pattern SINGLETON per imporre che si possa istanziare un oggetto al massimo per 1 volta


        // dal punto di vista del main:
        //   chiama il metodo getter getIstanza ==> 
        //   nel getIstanza viene controllato che la variabile istanza possiede effettivamente già un'istanza
        //   - se esiste già, viene restituita
        //   - altrimenti, viene creata (col costruttore PRIVATO), e poi restituita
        //  QUINDI, getIstanza può venire invocato qualnte volte voglio, tutte le volte che ne ho bisogno.
        //      il COSTRUTTORE verrà invocato solo la prima volta che chiamo getIstanza
        //      tutte le volte successive istanza sarà già istanziato e quindi istanza == null sara FALSE

        // a che cosa mi serve limitare il numero di istanze?
        //  NON MI SERVE CERTO PER LE CLASSI MODELLO COME LE ABBIAMO VISTE FINORA => la classe Persona non ha tanto senso farla Singleton
        //      ad esempio sarebbe molto utile con i DAO perchè ho bisogno in quel caso di un'istanza sola

        Persona p = Persona.getIstanza();

        System.out.println(Persona.getIstanza().toString());
        System.out.println(p);
    }
}
