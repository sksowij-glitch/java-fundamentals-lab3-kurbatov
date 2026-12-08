package lab08;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class MovieDatabase {
    private Set<Movie> movies;
    private Set<Actor> actors;
    private Map<String, Movie> moviesByTitle;

    public MovieDatabase() {
        this.movies = new HashSet<Movie>();
        this.actors = new HashSet<Actor>();
        this.moviesByTitle = new HashMap<String, Movie>();
    }

    public void addMovie(Movie movie) {
        if (movies.add(movie)) {
            moviesByTitle.put(movie.getTitle(), movie);
        }
    }

    public void addActor(Actor actor) {
        actors.add(actor);
    }

    public Set<Movie> getMovies() {
        return movies;
    }

    public Set<Actor> getActors() {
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
    public Set<Actor> getCoActors(Actor targetActor) {
        Set<Actor> coActors = new HashSet<Actor>();

        for (Movie movie : targetActor.getMovies()) {
            for (Actor colleague : movie.getActors()) {
                if (!colleague.equals(targetActor)) {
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

    // Додатково (Map): швидкий пошук фільму за назвою
    public Movie findMovieByTitle(String title) {
        return moviesByTitle.get(title);
    }

    // Додатково (Map): кількість фільмів для кожного актора
    public Map<Actor, Integer> getActorMovieCounts() {
        Map<Actor, Integer> counts = new HashMap<Actor, Integer>();
        for (Actor actor : actors) {
            counts.put(actor, actor.getMovies().size());
        }
        return counts;
    }
}
