package controller;

import view.View;
import entities.Album;
import service.AlbumService;

public class AlbumController {
    private final AlbumService albumService;
    private final View view;

    public AlbumController() {
        albumService = AlbumService.getInstance();
        view = new View("templates");
    }

    public String list() {
        String albumGraficato = new String();
        for (Album a : albumService.findAll()) {
            albumGraficato += view.renderAlbum(a) + "\n";
        }
        return albumGraficato;
    }

    public String showAlbum(String nome) {
        String albumGraficato = new String();
        Album a = albumService.findByName(nome);
        albumGraficato += view.renderAlbum(a) + "\n";
        return albumGraficato;
    }
}
