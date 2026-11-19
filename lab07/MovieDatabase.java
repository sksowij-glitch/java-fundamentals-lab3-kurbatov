package lab07;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Клас База даних про кіно
 * Зберігає список усіх фільмів та список усіх акторів.
 * Містить реалізацію трьох задач відповідно до варіанту 8:
 * - Задача 1: спосіб (а) - нетипізований ітератор
 * - Задача 2: спосіб (c) - типізований цикл for-each
 * - Задача 3: спосіб (b) - типізований ітератор
 */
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

    /**
     * Задача 1: Визначити, чи є актор, який не зіграв в жодному фільмі.
     * За варіантом 8 використовується метод: а) нетипізований ітератор.
     *
     * @return true, якщо знайдено хоча б одного актора без фільмів; false - якщо всі мають ролі.
     */
    public boolean hasActorWithoutMovies() {
        // Застосовуємо нетипізований ітератор (Raw Iterator)
        Iterator it = actors.iterator();

        while (it.hasNext()) {
            // Обов'язкове явне приведення типів
            Actor actor = (Actor) it.next();

            if (actor.getMovies().isEmpty()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Задача 2: Скласти список акторів, з якими коли-небудь в одному фільмі грав заданий актор.
     * За варіантом 8 використовується метод: c) типізований цикл «for-each».
     *
     * @param targetActor заданий актор
     * @return список колег-акторів (без повторів і без самого цільового актора)
     */
    public List<Actor> getCoActors(Actor targetActor) {
        List<Actor> coActors = new ArrayList<Actor>();

        // Зовнішній цикл for-each: перебираємо фільми заданого актора
        for (Movie movie : targetActor.getMovies()) {
            // Внутрішній цикл for-each: перебираємо акторів кожного такого фільму
            for (Actor colleague : movie.getActors()) {
                // Додаємо, якщо це не сам актор і його ще немає в результуючому списку
                if (!colleague.equals(targetActor) && !coActors.contains(colleague)) {
                    coActors.add(colleague);
                }
            }
        }
        return coActors;
    }

    /**
     * Задача 3: Знайти фільм з найбільшою кількістю акторів.
     * За варіантом 8 використовується метод: b) типізований ітератор.
     *
     * @return фільм з найбільшою кількістю акторів, або null якщо фільмів немає
     */
    public Movie findMovieWithMaxActors() {
        if (movies.isEmpty()) {
            return null;
        }

        // Застосовуємо типізований ітератор (Generic Iterator)
        Iterator<Movie> it = movies.iterator();
        Movie maxMovie = it.next();

        while (it.hasNext()) {
            Movie currentMovie = it.next(); // Приведення типів не потрібне
            if (currentMovie.getActors().size() > maxMovie.getActors().size()) {
                maxMovie = currentMovie;
            }
        }
        return maxMovie;
    }
}
