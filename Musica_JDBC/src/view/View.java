package view;

import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import entities.Album;
import entities.Entity;
import entities.Song;

public class View {

    // percorso per arrivare al template ed aprirlo
    private String percorsoTemplate;

    public View(String percorsoTemplate) {
        this.percorsoTemplate = percorsoTemplate;
    }

    public String getPercorsoTemplate() {
        return percorsoTemplate;
    }

    public void setPercorsoTemplate(String percorsoTemplate) {
        this.percorsoTemplate = percorsoTemplate;
    }

    // metodo che legge il contenuto di un file
    // cioè leggo il cotenuto del template così com'è e lo salvo in una stringa
    public String loadTemplate(String nomeTemplate) {
        String templateCaricato = "";
        String percorsoTemplateCompleto = percorsoTemplate + "/" + nomeTemplate;
        try (Scanner scanner = new Scanner(new File(percorsoTemplateCompleto))) {
            while (scanner.hasNextLine()) {
                templateCaricato += scanner.nextLine() + "\n";
            }
            // tolgo l'ultimo a capo
            if (templateCaricato.length() > 0) {
                templateCaricato = templateCaricato.substring(0, templateCaricato.length() - 1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return templateCaricato;
    }

    // metodo che usa il metodo sopra per caricare il template e poi fare il replace
    // dei placeholder
    // con il dato richiesto
    // il dato viene preso da un oggetto passato in input al metodo.
    public String render(Entity e) {
        String template = loadTemplate("Entity.txt");
        template = template.replace("[ID]", String.valueOf(e.getId()));
        if (e instanceof Song s) {
            template += renderSong(s) + "\n--------------------------------------";
        } else if (e instanceof Album a) {
            template += renderAlbum(a) + "\n--------------------------------------";
        }

        return template;
    }

    public String renderAlbum(Entity album) {
        String template = loadTemplate("Album.txt");
        if (album instanceof Album a) {
            String check = "";
            if (a.getSongs() == null) {
                check = "no songs";
            } else if (a.getSongs().isEmpty()) {
                check = "no songs";
            } else {
                check = renderMap(a.getSongs());
            }
            template = template.replace("[NOME]", a.getName())
                    .replace("[DATA_RILASCIO]", String.valueOf(a.getYear()))
                    .replace("[LISTA_CANZONI]", check);
        }
        return template;
    }

    public String renderSong(Entity song) {
        String template = loadTemplate("Song.txt");
        if (song instanceof Song a) {
            template = template.replace("[NOME]", a.getName())
                    .replace("[DURATA]", String.valueOf(a.getDuration()));
        }
        return template;
    }

    public String renderMap(Map<Integer, Song> map) {
        String ris = "";
        for (Song s : map.values()) {
            ris += renderSong(s);
        }
        return ris;
    }

    public String renderList(List<Song> songs) {
        String ris = "";
        for (Song s : songs) {
            ris += render(s);
        }
        return ris;
    }
}
