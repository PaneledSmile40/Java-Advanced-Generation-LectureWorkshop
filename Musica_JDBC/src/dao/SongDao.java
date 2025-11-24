package dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import database.Database;
import database.IDatabase;
import entities.EntitiesFactory;
import entities.Entity;
import entities.Song;

public class SongDao implements GenericDao<Song> {

    private final IDatabase DATABASE;

    private final String INSERT = "INSERT INTO song (name,duration) VALUES (?,?)";
    private final String READ = "SELECT * FROM song";
    private final String DELETE = "DELETE FROM song WHERE id = ?";
    private final String UPDATE = "UPDATE song SET name = ?, duration = ? WHERE id = ?";
    private final String READONE = "SELECT * FROM song WHERE id = ?";
    private final String READBYNAME = "SELECT * FROM song WHERE name = ?";
    private final String UPDATEFK = "UPDATE song SET album_id = ? WHERE id = ?";

    private static SongDao instance = null;

    public static synchronized SongDao getInstance() {
        if (instance == null) {
            instance = new SongDao();
        }
        return instance;
    }

    // costruttore
    private SongDao() {
        DATABASE = Database.getInstance();
    }

    @Override
    public Integer addEntity(Song e) {
        if (e != null) {
            return DATABASE.executeUpdate(INSERT,
                    e.getName(),
                    (e.getDuration() == null ? null : String.valueOf(e.getDuration())));
        }
        return 0;
    }

    @Override
    public List<Song> readAll() {
        List<Song> songs = new ArrayList<>();
        Map<Integer, Map<String, String>> result = DATABASE.executeDQL(READ);
        if (!result.isEmpty()) {
            for (Map<String, String> row : result.values()) {
                row.put("tipoOggetto", "song");
                Song song = (Song) EntitiesFactory.getInstance().make(row);
                songs.add(song);
            }
        }
        return songs;
    }

    @Override
    public void update(Song e) {
        if (e != null) {
            DATABASE.executeUpdate(UPDATE,
                    e.getName(),
                    (e.getDuration() == null ? null : String.valueOf(e.getDuration())),
                    (e.getId() == null ? null : String.valueOf(e.getId())));
        }
    }

    @Override
    public void delete(Integer id) {
        if (id != null) {
            DATABASE.executeUpdate(DELETE,
                    String.valueOf(id));
        }
    }

    @Override
    public Entity findById(Integer id) {
        if (id != null) {
            Map<Integer, Map<String, String>> result = DATABASE.executeDQL(READONE, String.valueOf(id));
            if (result.size() == 1) {
                for (Map.Entry<Integer, Map<String, String>> coppia : result.entrySet()) {
                    coppia.getValue().put("tipoOggetto", "song");
                    Entity e = EntitiesFactory.getInstance().make(coppia.getValue());
                    // System.out.println("Canzone trovata: " + e);
                    return e;
                }
            }
        }
        return null;
    }

    public Map<Integer, Song> findByName(String name) {
        if (name != null && !name.isEmpty()) {
            Map<Integer, Song> songs = new HashMap<>();
            Map<Integer, Map<String, String>> result = DATABASE.executeDQL(READBYNAME, name);
            if (!result.isEmpty()) {
                for (Entry<Integer, Map<String, String>> entry : result.entrySet()) {
                    entry.getValue().put("tipoOggetto", "song");
                    Song song = (Song) EntitiesFactory.getInstance().make(entry.getValue());
                    songs.put(song.getId(), song);
                }
            }
            return songs;
        }
        return null;
    }

    public void updateFK(Integer albumId, Integer songId) {
        if (albumId != null && songId != null) {
            DATABASE.executeUpdate(UPDATEFK,
                    String.valueOf(albumId),
                    String.valueOf(songId));
        }
    }

    // se voglio gestire l'assegnazione di ogni canzone al suo album
    // posso creare un metodo in SongDao che faccia questa associazione
    // sapendo quale sia l'id di un album posso inserire in esso la canzone che gli
    // appartiene
    public Map<Integer, Song> readByIdAlbum(Integer idAlbum) {
        Map<Integer, Song> listaCanzoni = new HashMap<>();
        Song s = null;
        // prendo le canzoni di uno specifico album
        String query = "SELECT s.id,s.name,s.duration " +
                "FROM song s JOIN album a ON s.album_id = a.id WHERE a.id = ?";
        Map<Integer, Map<String, String>> canzoni = DATABASE.executeDQL(query, String.valueOf(idAlbum));
        for (Entry<Integer, Map<String, String>> coppia : canzoni.entrySet()) {
            coppia.getValue().put("tipoOggetto", "song");
            s = (Song) EntitiesFactory.getInstance().make(coppia.getValue());
            listaCanzoni.put(coppia.getKey(), s);
        }
        return listaCanzoni;
    }
}
