package main;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import database.DaoAeroplani;
import database.DaoPasseggeri;
import database.DaoViaggi;
import entities.Entity;
import factory.Factory;

public class MainInterattivo {
    public static void main(String[] args) {
        Scanner tastiera = new Scanner(System.in);
        System.out.println("Benvenuto nell'agenzia di viaggi Jaita127!");

        boolean esci = false;
        do{
            System.out.println("\nSeleziona il comando da eseguire: " +
                                    "\n1 - Stampa tutti i viaggi" + 
                                    "\n2 - Stampa tutti gli aeroplani" + 
                                    "\n3 - Aggiungi un passeggero" +
                                    "\n4 - Aggiungi un aeroplano" +
                                    "\n5 - Modifica un aeroplano" + 
                                    "\n6 - Elimina un viaggio" + 
                                    "\n7 - Stampa un passeggero" +
                                    "\n8 - Calcola la media dell'età dei passeggeri" +
                                    "\n9 - Stampa numero di aeroplani" +
                                    "\n10 - Stampa aereo da manutenere" +
                                    "\n11 - Stampa viaggio per destinazione" +
                                    "\n0 - Esci");
            switch(Integer.parseInt(tastiera.nextLine())){
                case 1:
                    //IDao daov = DaoViaggi.getInstance();
                    //System.out.println(daov.stampaTutti());
                    System.out.println("Ecco l'elenco dei viaggi:"+DaoViaggi.getInstance().stampaTutti());
                break;
                case 2:
                    System.out.println("Ecco l'elenco degli aeroplani:"+DaoAeroplani.getInstance().stampaTutti());
                break;
                case 3:
                    System.out.println("Inserisci il nominativo: ");
                    String nominativo = tastiera.nextLine();
                    System.out.println("Inserisci l'età: ");
                    int eta = Integer.parseInt(tastiera.nextLine()); // se uso le mappe posso salvarlo direttamente in una stringa

                    Map<String, String> passeggero = new HashMap<>();
                    passeggero.put("id","0");
                    passeggero.put("nominativo",nominativo);
                    passeggero.put("eta",String.valueOf(eta));
                    // Passeggero p = new Passeggero(eta, nominativo, eta);

                    if(DaoPasseggeri.getInstance().create(Factory.makePasseggero(passeggero))){
                        System.out.println("Passeggero " + nominativo + "inserito con successo!");
                    }else{
                        System.out.println("Errore nell'inserimento del passeggero " + nominativo);
                    }
                break;
                case 4:
                {
                    System.out.println("Inserisci la compagnia: ");
                    String compagnia = tastiera.nextLine();
                    System.out.println("Inserisci il modello: ");
                    String modello = tastiera.nextLine();
                    System.out.println("Inserisci la data di manutenzione: ");
                    String dataProssimaManutenzione = tastiera.nextLine();

                    Map<String, String> aeroplano = new HashMap<>();
                    aeroplano.put("id", "-3");
                    aeroplano.put("compagnia",compagnia);
                    aeroplano.put("modello",modello);
                    aeroplano.put("dataProssimaManutenzione",dataProssimaManutenzione);
                    
                    
                    if(DaoAeroplani.getInstance().create(Factory.makeAeroplano(aeroplano))){
                        System.out.println("Aeroplano" + modello + "inserito con successo!");
                    }else{
                        System.out.println("Errore nell'inserimento dell'aeroplano " + modello);
                    }
                }
                break;
                case 5:
                {
                    System.out.println("Inserisci l'id dell'aeroplano da modificare");
                    int id = Integer.parseInt(tastiera.nextLine());
                    Entity e = DaoAeroplani.getInstance().read(id);
                    if(e != null)
                    {
                        System.out.println("Aeroplano trovato:\n" + DaoAeroplani.getInstance().stampaPerId(id));
                        System.out.println("Inserisci la compagnia: ");
                        String compagnia = tastiera.nextLine();
                        System.out.println("Inserisci il modello: ");
                        String modello = tastiera.nextLine();
                        System.out.println("Inserisci la data di manutenzione: ");
                        String dataProssimaManutenzione = tastiera.nextLine();

                        Map<String, String> aeroplano = new HashMap<>();
                        aeroplano.put("id", String.valueOf(id));
                        aeroplano.put("compagnia",compagnia);
                        aeroplano.put("modello",modello);
                        aeroplano.put("dataProssimaManutenzione",dataProssimaManutenzione);
                        
                        
                        if(DaoAeroplani.getInstance().update(Factory.makeAeroplano(aeroplano))){
                            System.out.println("Aeroplano" + modello + "modificato con successo!");
                        }else{
                            System.out.println("Errore nella modifica dell'aeroplano " + modello);
                        }
                    }
                    else{
                        System.out.println("Aeroplano non trovato");
                    }
                }
                break;
                case 6:
                {
                    System.out.println("Inserisci l'id del viaggio da eliminare");
                    int id = Integer.parseInt(tastiera.nextLine());
                    Entity e = DaoViaggi.getInstance().read(id);
                    if(e != null)
                    {
                        System.out.println("Viaggio trovato:\n" + DaoViaggi.getInstance().stampaPerId(id));
                        System.out.println("Sei sicuro di voler eliminare questo viaggio? (Y/N)");
                        if (tastiera.nextLine().equalsIgnoreCase("Y")) {
                            DaoViaggi.getInstance().delete(id);
                        }
                        
                    }
                    else{
                        System.out.println("viaggio non trovato");
                    }
                }
                break;
                case 7:
                {
                    System.out.println("Inserisci l'id del passeggero da visualizzare");
                    int id = Integer.parseInt(tastiera.nextLine());
                    Entity e = DaoPasseggeri.getInstance().read(id);
                    if(e != null)
                    {
                        System.out.println("Passeggero trovato:\n" + DaoPasseggeri.getInstance().stampaPerId(id));
                    }
                    else{
                        System.out.println("passegero non trovato");
                    }
                }
                break;
                case 8:
                    System.out.println("L'età media dei passeggeri è " + DaoPasseggeri.getInstance().mediaEta() + " anni");
                    System.out.println("\n---\n utilizzando il metodo senza query: ");
                    System.out.println("L'età media dei passeggeri è " + DaoPasseggeri.getInstance().mediaEtaSenzaQuery() + " anni");
                break;
                case 9:
                    System.out.println("Il numero di aeroplani è : " + DaoAeroplani.getInstance().contaElementi());
                break;
                case 10:
                    System.out.println("L'aereo con manutenzione più prossima è: " + DaoAeroplani.getInstance().aereoDaManutenere().toString());
                break;
                case 11:
                    System.out.println("Inserisci la destinazione: ");
                    String destinazioneDaCercare = tastiera.nextLine();
                    // List<Entity> lista = DaoViaggi.getInstance().readPerDestinazione(destinazioneDaCercare);
                    if(DaoViaggi.getInstance().readPerDestinazione(destinazioneDaCercare).isEmpty())
                    {
                        System.out.println("Non ci sono viaggi con detsinazione " +destinazioneDaCercare);
                    } else{
                        System.out.println("I viaggi con destinazione "+ destinazioneDaCercare + " sono:");
                        for(Entity e : DaoViaggi.getInstance().readPerDestinazione(destinazioneDaCercare)){
                            System.out.println(e.toString());
                        }
                    }
                break;
                case 0:
                    esci = true;
                break;
            }


        }while(!esci);

        System.out.println("Arrivederci!");

        tastiera.close();
    }

}
