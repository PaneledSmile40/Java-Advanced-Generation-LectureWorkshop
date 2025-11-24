package contracts;

import java.util.List;
import entities.Entity;

public interface IDAO {
    public List<Entity> read();

    public boolean create(Entity e);

    public boolean update(Entity e);

    public boolean delete(int id);

}