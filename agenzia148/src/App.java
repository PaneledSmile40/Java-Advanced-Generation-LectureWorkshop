import dao.ViaggioDAO;
import entities.Viaggio;

public class App {
    public static void main(String[] args) throws Exception {
        ViaggioDAO vDao = new ViaggioDAO();
        Viaggio sfasciamose = new Viaggio(0, "bangkok ", 300.50);

        // vDao.create(sfasciamose);
        // System.out.println(vDao.read());
        // sfasciamose.setId(vDao.read().getLast().getId());
        // sfasciamose.setBiglietto(250.00);
        // vDao.update(sfasciamose);
        // System.out.println(vDao.read());
        // vDao.delete(sfasciamose);
        // System.out.println(vDao.read());
        // vDao.delete(vDao.read().getLast().getId());

    }
}
