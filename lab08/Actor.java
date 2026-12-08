package lab08;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Actor {
    private String name;
    private Set<Movie> movies;

    public Actor(String name) {
        this.name = name;
        this.movies = new HashSet<Movie>();
    }

    public String getName() {
        return name;
    }

    public Set<Movie> getMovies() {
        return movies;
    }

    public void addMovie(Movie movie) {
        movies.add(movie);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Actor actor = (Actor) o;
        return Objects.equals(name, actor.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return name;
    }
}
