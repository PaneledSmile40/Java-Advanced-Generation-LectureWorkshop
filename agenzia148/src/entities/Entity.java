package entities;

public abstract class Entity {

    private int id;

    public Entity(int id) {
        this.id = id;
    }

    public Entity() {
        // TODO Auto-generated constructor stub
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return id + "";
    }

}