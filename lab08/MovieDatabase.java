package lab08;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class MovieDatabase {
    private List<Movie> movies;
    private List<Actor> actors;

    public MovieDatabase() {
        this.movies = new ArrayList<Movie>();
        this.actors = new ArrayList<Actor>();
    }

    public void addMovie(Movie movie) {
        if (!movies.contains(movie)) {
            movies.add(movie);
        }
    }

    public void addActor(Actor actor) {
        if (!actors.contains(actor)) {
            actors.add(actor);
        }
    }

    public List<Movie> getMovies() {
        return movies;
    }

    public List<Actor> getActors() {
        return actors;
    }

    // Задача 1: нетипізований ітератор (спосіб а)
    public boolean hasActorWithoutMovies() {
        Iterator it = actors.iterator();
        while (it.hasNext()) {
            Actor actor = (Actor) it.next();
            if (actor.getMovies().isEmpty()) {
                return true;
            }
        }
        return false;
    }

    // Задача 2: типізований цикл for-each (спосіб c)
    public List<Actor> getCoActors(Actor targetActor) {
        List<Actor> coActors = new ArrayList<Actor>();

        for (Movie movie : targetActor.getMovies()) {
            for (Actor colleague : movie.getActors()) {
                if (!colleague.equals(targetActor) && !coActors.contains(colleague)) {
                    coActors.add(colleague);
                }
            }
        }
        return coActors;
    }

    // Задача 3: типізований ітератор (спосіб b)
    public Movie findMovieWithMaxActors() {
        if (movies.isEmpty()) {
            return null;
        }

        Iterator<Movie> it = movies.iterator();
        Movie maxMovie = it.next();

        while (it.hasNext()) {
            Movie current = it.next();
            if (current.getActors().size() > maxMovie.getActors().size()) {
                maxMovie = current;
            }
        }
        return maxMovie;
    }
}
