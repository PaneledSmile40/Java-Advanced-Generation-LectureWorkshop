import java.lang.reflect.Constructor;
import java.util.List;
import java.util.Map;

import view.View;

import dao.AlbumDao;
import dao.SafeAlbumDao;
import dao.SongDao;
import entities.Album;
import entities.EntitiesFactory;
import entities.Song;

public class App {
    public static void main(String[] args) throws Exception {

        // // test singleton con reflection
        // System.out.println("TEST SU SINGLETON CON REFLECTION");
        // // provo a creare due istanze forzando il singleton con la reflection
        // AlbumDao a1 = AlbumDao.getInstance();

        // Constructor<AlbumDao> constructor = AlbumDao.class.getDeclaredConstructor();
        // // forzo l'accesso ai costruttori
        // constructor.setAccessible(true);

        // AlbumDao a2 = constructor.newInstance();
        // // le due istanze sono diverse
        // System.out.println(a1 == a2);

        // System.out.println("\nTEST SU SINGLETON SAFE CON REFLECTION");
        // // uso SafeAlbumDao per evitare che si forzi il costruttore con la reflection
        // SafeAlbumDao a3 = SafeAlbumDao.getInstance();
        // Constructor<SafeAlbumDao> costruttori =
        // SafeAlbumDao.class.getDeclaredConstructor();
        // costruttori.setAccessible(true);
        // // SafeAlbumDao a4 = costruttori.newInstance();//questa riga dovrebbe
        // generare
        // // un'eccezione se
        // // esiste già un'istanza di SafeAlbumDao

        // // System.out.println("a3 ha lo stesso riferimento di a4?: " + (a3==a4));

        // // se la classe safe ha funzionato dovreste avere un'eccezione in console:
        // // Exception in thread "main" java.lang.reflect.InvocationTargetException
        // // Caused by: java.lang.AssertionError: stai provando a duplicare l'istanza

        SongDao s = SongDao.getInstance();
        // Song song = (Song) EntitiesFactory.make("SONG");
        // song.setName("Lift");
        // song.setDuration(4.07);
        // Integer id = s.addEntity(song);
        // song.setId(id);
        // System.out.println("Id della canzone appena inserita: " + id);
        // System.out.println("Leggo la canzone appena inserita: " + s.findById(id));

        // Map<Integer, Song> songs = s.findByName("Lift");
        // for (Song song2 : songs.values()) {
        // System.out.println(song2);
        // }

        // System.out.println("cancello la canzone con id: " + id + "\n" + song);
        // s.delete(id);
        // System.out.println("Leggo la canzone appena cancellata: " + s.findById(id));

        // // aggiorno la canzone
        // Song song2 = (Song) s.findById(2);
        // System.out.println("Leggo la canzone con id 2: " + song2);
        // song2.setName("Lift (Remix)");
        // song2.setDuration(4.20);
        // s.update(song2);
        // System.out.println("Leggo la canzone aggiornata: " + s.findById(2));

        // System.out.println("tutte le canzoni dell'album con id 1:");
        // Map<Integer, Song> canzoniAlbum1 = s.readByIdAlbum(2);
        // for (Song canzone : canzoniAlbum1.values()) {
        // System.out.println(canzone);
        // }
        View view = new View("./templates");
        // View view = new View("C:\\Users\\matth\\Desktop\\It\\Z- Generation
        // Italy\\java vscode\\Musica_JDBC\\templates");
        System.out.println("tutte le canzoni:");
        List<Song> tutteLeCanzoni = s.readAll();
        for (Song canzone : tutteLeCanzoni) {
            System.out.println(view.renderSong(canzone));
        }

        // System.out.println("Faccio l'update della FK dell'album con id 1 alla canzone
        // con id 3");
        // System.out.println("Canzoni dell'album con id 1 prima dell'update:");
        // Map<Integer, Song> canzoniPrimaUpdate = s.readByIdAlbum(1);
        // for (Song canzone : canzoniPrimaUpdate.values()) {
        // System.out.println(canzone);
        // }
        // s.updateFK(1, 3);
        // System.out.println("leggo le canzoni dell'album con id 1:");
        // Map<Integer, Song> canzoniAlbum = s.readByIdAlbum(1);
        // for (Song canzone : canzoniAlbum.values()) {
        // System.out.println(canzone);
        // }

        // System.out.println("TEST SU ALBUM\n");
        // AlbumDao ad = AlbumDao.getInstance();
        // System.out.println("Leggo tutti gli album:");
        // List<Album> albums = ad.readAll();
        // for (Album album : albums) {
        // System.out.println(album);
        // }

        // Album album = (Album) EntitiesFactory.make("ALBUM");
        // album.setName("OK Computer");
        // album.setYear(1997);
        // Integer idAlbum = ad.addEntity(album);
        // album.setId(idAlbum);
        // System.out.println("Id del nuovo album appena inserito: " + idAlbum);
        // System.out.println("Leggo l'album appena inserito: " + ad.findById(idAlbum));

        // System.out.println("aggiorno l'album con id: " + idAlbum);
        // album.setName("OK Computer (Remastered)");
        // album.setYear(1998);
        // ad.update(album);
        // System.out.println("Leggo l'album aggiornato: " + ad.findById(idAlbum));

        // System.out.println(
        // "cerco l'album con nome OK Computer (Remastered): " + ad.findByName("OK
        // Computer (Remastered)"));
        // System.out.println("cerco l'album che contiene una canzone con nome Lift: " +
        // ad.findBySongName("Lift"));

        // System.out.println("cancello l'album con id: " + idAlbum + "\n" + album);
        // ad.delete(idAlbum);
        // System.out.println("Leggo l'album appena cancellato: " +
        // ad.findById(idAlbum));

    }
}
