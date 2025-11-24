package entities;

// entity è una classe astratta che ha solo la proprieta id che è comune a tutte le classi
// e anche a tutte le tabelle poer cui verrà estesa da tutte le classi modello

public abstract class Entity implements IMappable {

    private int id;

    public Entity(int id) {
        this.id = id;
    }

    public Entity() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "id=" + id;
    }

}
