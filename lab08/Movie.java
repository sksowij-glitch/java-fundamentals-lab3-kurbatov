package lab08;

import java.util.ArrayList;
import java.util.List;

public class Movie {
    private String title;
    private List<Actor> actors;

    public Movie(String title) {
        this.title = title;
        this.actors = new ArrayList<Actor>();
    }

    public String getTitle() {
        return title;
    }

    public List<Actor> getActors() {
        return actors;
    }

    public void addActor(Actor actor) {
        if (!actors.contains(actor)) {
            actors.add(actor);
            actor.addMovie(this);
        }
    }

    @Override
    public String toString() {
        return title;
    }
}
