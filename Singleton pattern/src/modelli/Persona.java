package modelli;

//      qualunque classe che estenderà Persona potrebbe creare dei problemi:
//      quando andrò ad istanziare degli oggetti della classe figlia si potrebbe rompere il principio di avere una sola istanza
// FINAL --> LA CLASSE SU CUI VOGLIO IMPLEMENTARE UN SINGLETON sarà FINAL
//      IN QUESTO MODO EVITO IL PROBLEMA CHE POTREBBE VENIRE FUORI CON EVENTUALI CLASSI FIGLIE
public final class Persona {

    // andiamo a ragionare sul costruttore visto che stiamo parlando di limitare le
    // istanze...
    // COSTRUTTORE PRIVATE: sto negando la creazione di un oggetto Persona
    // dall'esterno della classe
    private Persona() {
    }

    // variabile statica, metodo statico che limitano il numero delle istanze in
    // qualche modo..
    // VARIABILE STATICA DELLO STESSO TIPO DELLA CLASSE:
    private static Persona istanza;

    // METODO STATICO DELLO STESSO TIPO DELLA CLASSE:
    // RESTITUISCE L'ISTANZA
    public static Persona getIstanza() {
        if (istanza == null) {
            istanza = new Persona();
        }
        return istanza;
    }

    // II MODO

    // ALTRIMENTI IN maniera un po piu elegante posso sostituire la proprieta e il
    // metodo static in questo modo:

    // private static final Persona INSTANCE = new Persona();

    // public static Persona getInstance() {
    // return INSTANCE;
    // }
}
