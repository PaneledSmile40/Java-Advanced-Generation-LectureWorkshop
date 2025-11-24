package controller;

import service.SongService;

public class SongController {
    private final SongService songService;

    public SongController() {
        songService = SongService.getInstance();
    }
}
