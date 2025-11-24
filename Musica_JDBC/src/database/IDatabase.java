package database;

import java.util.Map;

//interfaccia che incapsula la classe Database
public interface IDatabase {

    Map<Integer, Map<String, String>> executeDQL(String query, String... parametri);

    Integer executeUpdate(String comando, String... parametri);

    // PATTERN
    // CREAZIONALI: factory(centralizza la creazione degli oggetti)
    // singleton: vincola ad una sola istanza

    // STRUTTURALI: facade(superinterfaccia che nasconde altre interfacce connesse
    // in modo confuso e complesso)
    // ARCHITETTURALI, COMPORTAMENTALI

    // nome
    // problema
    // soggetti
    // soluzione ->
    // conseguenze

}
