package service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import entities.Entity;

import dao.AlbumDao;
import entities.Album;

public final class AlbumService {
    private final SongService songService = SongService.getInstance();
    private static AlbumService instance;

    private final AlbumDao albumDao;

    private AlbumService() {
        albumDao = AlbumDao.getInstance();
    }

    public static synchronized AlbumService getInstance() {
        if (instance == null) {
            instance = new AlbumService();
        }
        return instance;
    }

    public AlbumDao getAlbumDao() {
        return albumDao;
    }

    public Integer save(Album a) {
        return albumDao.addEntity(a);
    }

    public List<Album> findAll() {
        return albumDao.readAll();
    }

    public void update(Album a) {
        albumDao.update(a);
    }

    public void delete(Integer id) {
        albumDao.delete(id);
    }

    public Album findById(Integer id) {
        // TODO
        return null;
    }

    public Album findByName(String name) {
        if (name != null && !name.isBlank()) {
            return albumDao.findByName(name);
        }
        return null;
    }

    public List<Album> findAlbumsBySongName(String name) {
        List<Album> lista = new ArrayList<>();
        if (name == null || name.isBlank()) {
            Map<Integer, Album> ris = albumDao.findBySongName(name);
            for (Album a : ris.values()) {
                lista.add(a);
            }
        }
        return lista;

    }
}
