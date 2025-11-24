package service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import dao.SongDao;
import entities.Entity;
import entities.Song;

public class SongService {
    private static SongService instance;
    private final SongDao songDao;

    private SongService() {
        songDao = SongDao.getInstance();
    }

    public static synchronized SongService getInstance() {
        if (instance == null) {
            instance = new SongService();
        }
        return instance;
    }

    public List<Song> findAll() {
        return songDao.readAll();
    }

    /*
     * public Integer save(Song s) {
     * if (s == null)
     * return null;
     * return songDao.addEntity(s);
     * }
     * 
     * public void update(Song s) {
     * if (s == null || s.getId() == null)
     * return;
     * songDao.update(s);
     * }
     */

    public Integer saveUp(Song s) {
        if (s == null)
            return null;
        if (s.getId() == null || s.getId() == 0) {
            return songDao.addEntity(s);
        } else {
            songDao.update(s);
            return 1;

        }
    }

    public void delete(Integer id) {
        if (id == null)
            return;
        songDao.delete(id);
    }

    public Song findById(Integer id) {
        Entity e = null;
        if (id == null)
            return null;
        e = songDao.findById(id);
        if (e != null && e instanceof Song s) {
            return s;
        }
        return null;
    }

    public List<Song> findByName(String name) {
        List<Song> canzoni = new ArrayList<>();
        if (name != null && !name.isBlank()) {
            Map<Integer, Song> songs = songDao.findByName(name);
            for (Song s : songs.values()) {
                canzoni.add(s);
            }
        }
        return canzoni;
    }

    public void assegnaAlbumASong(Integer songId, Integer albumId) {
        // if (songId == null || albumId == null)return;
        songDao.updateFK(albumId, songId);
    }

}
