package dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import database.Database;
import database.IDatabase;
import entities.Album;
import entities.EntitiesFactory;
import entities.Entity;

public final class AlbumDao implements GenericDao<Album> {

    private final IDatabase DATABASE;
    private static AlbumDao instace;

    private final String INSERT = "INSERT INTO album (name,year) VALUES(?,?)";
    private final String READALL = "SELECT * FROM ALBUM";
    private final String READBYID = "SELECT * FROM album WHERE id = ?";
    private final String UPDATE = "UPDATE album SET name = ?, year = ? WHERE id = ?";
    private final String DELETE = "DELETE FROM album WHERE id = ?";
    private final String READBYNAME = "SELECT * FROM album a WHERE a.name = ?";
    private final String READBYSONGNAME = "SELECT DISTINCT a.id,a.name,a.year\n" + //
            "FROM album a JOIN song s ON a.id = s.album_id\n" + //
            "WHERE s.name LIKE ?";

    private AlbumDao() {
        // indico come ottengo l'oggetto database
        DATABASE = Database.getInstance();
    }

    public static synchronized AlbumDao getInstance() {
        if (instace == null) {
            instace = new AlbumDao();
        }
        return instace;
    }

    @Override
    public Integer addEntity(Album e) {
        if (e != null) {
            return DATABASE.executeUpdate(INSERT,
                    e.getName(),
                    (e.getYear() == null ? null : String.valueOf(e.getYear())));
        }
        return 0;
    }

    @Override
    public List<Album> readAll() {
        List<Album> albums = new ArrayList<>();
        Map<Integer, Map<String, String>> result = DATABASE.executeDQL(READALL);
        if (!result.isEmpty()) {
            for (Entry<Integer, Map<String, String>> entry : result.entrySet()) {
                Map<String, String> row = entry.getValue();
                row.put("tipoOggetto", "album");
                Album album = (Album) EntitiesFactory.getInstance().make(row);
                albums.add(album);
            }
        }
        return albums;
    }

    @Override
    public void update(Album e) {
        if (e != null && e.getId() != null) {
            DATABASE.executeUpdate(UPDATE,
                    e.getName(),
                    (e.getYear() == null ? null : String.valueOf(e.getYear())),
                    String.valueOf(e.getId()));
        }

    }

    @Override
    public void delete(Integer id) {
        if (id == null)
            return;
        DATABASE.executeUpdate(DELETE,
                String.valueOf(id));
    }

    @Override
    public Entity findById(Integer id) {
        if (id != null && id > 0) {
            Entity album = null;
            Map<Integer, Map<String, String>> result = DATABASE.executeDQL(READBYID, String.valueOf(id));
            if (result.size() == 1) {
                for (Entry<Integer, Map<String, String>> entry : result.entrySet()) {
                    Map<String, String> row = entry.getValue();
                    row.put("tipoOggetto", "album");
                    album = EntitiesFactory.getInstance().make(row);
                }
                return album;
            }
        }
        return null;
    }

    public Album findByName(String name) {
        if (name != null && !name.isEmpty()) {
            Album album = null;
            Map<Integer, Map<String, String>> result = DATABASE.executeDQL(READBYNAME, name);
            if (!result.isEmpty()) {
                for (Entry<Integer, Map<String, String>> entry : result.entrySet()) {
                    Map<String, String> row = entry.getValue();
                    row.put("tipoOggetto", "album");
                    album = (Album) EntitiesFactory.getInstance().make(row);
                }
                return album;
            }
        }
        return null;
    }

    public Map<Integer, Album> findBySongName(String name) {
        Map<Integer, Album> albums = new HashMap<>();
        if (name != null && !name.isEmpty()) {
            Map<Integer, Map<String, String>> result = DATABASE.executeDQL(READBYSONGNAME, "%" + name + "%");
            if (!result.isEmpty()) {
                for (Entry<Integer, Map<String, String>> entry : result.entrySet()) {
                    Map<String, String> row = entry.getValue();
                    row.put("tipoOggetto", "album");
                    Album album = (Album) EntitiesFactory.getInstance().make(row);
                    albums.put(album.getId(), album);
                }
            }
        }
        return albums;
    }

}
