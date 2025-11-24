package entities;

import java.util.Map;

public class Album extends Entity {

    private String name;
    private Integer year;

    // guardo la relazione in Java dal punto di vista dell'album
    // cioè dal lato 1
    // per cui album conosce le canzoni in esso inserite
    // queste canzoni le associeremo tramite query/metodi
    // per salvarle mi creo un una struttura dati
    // private Set<Song> songs;
    private Map<Integer, Song> songs = null;

    public Album() {
    }

    public Album(Integer id, String name, Integer year, Map<Integer, Song> songs) {
        super(id);
        setName(name);
        setYear(year);
        this.songs = songs;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        // TODO controllo no prima di una certa data e no nel futuro quindi > di
        // quest'anno
        this.year = year;
    }

    public Map<Integer, Song> getSongs() {
        return songs;
    }

    public void setSongs(Map<Integer, Song> songs) {
        this.songs = songs;
    }

    @Override
    public String toString() {
        return "Album [" + super.toString() + ", name=" + name + ", year=" + year +
                (songs == null || songs.isEmpty() ? "" : ", canzoni: \n " + leggiMappa(songs) + "]");
    }

    private String leggiMappa(Map<Integer, Song> mappa) {
        String ris = new String();
        for (Song song : mappa.values()) {
            ris += song + "\n";
        }
        return ris;
    }

}
