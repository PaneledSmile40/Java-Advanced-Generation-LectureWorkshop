package entities;

public class Song extends Entity {

    private String name;
    private Double duration;
    // song come tabella contiene la FK per cui se voglio vedere la relazione da
    // questo punto di vista
    // private Album album;

    public Song() {
    }

    public Song(Integer id, String name, Double duration) {
        super(id);
        setDuration(duration);
        setName(name);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        // TODO controllare che non sia apici vuoti " ", quindi empty o blank
        this.name = name;
    }

    public Double getDuration() {
        return duration;
    }

    public void setDuration(Double duration) {
        // TODO controllare la durata, range min e max
        this.duration = duration;
    }

    @Override
    public String toString() {
        return "Song [ " + super.toString() + ", name=" + name + ", duration=" + duration + "]";
    }

}
