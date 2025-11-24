package dao;

public final class SafeAlbumDao {

    private static boolean instaceCreated = false;

    private SafeAlbumDao() {
        if (instaceCreated) {
            throw new AssertionError("stai provando a duplicare l'istanza");
        }
        instaceCreated = true;
    }

    private static class SafeDao {
        private static final SafeAlbumDao INSTANCE = new SafeAlbumDao();
    }

    public static SafeAlbumDao getInstance() {
        return SafeDao.INSTANCE;
    }

}
