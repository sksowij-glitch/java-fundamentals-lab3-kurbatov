package lab08;

import java.util.Map;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        MovieDatabase db = new MovieDatabase();

        Actor leo = new Actor("Леонардо Ді Капріо");
        Actor brad = new Actor("Бред Пітт");
        Actor margot = new Actor("Марго Роббі");
        Actor cillian = new Actor("Кілліан Мерфі");
        Actor robert = new Actor("Роберт Дауні мол.");
        Actor novice = new Actor("Тарас Початківець");

        db.addActor(leo);
        db.addActor(brad);
        db.addActor(margot);
        db.addActor(cillian);
        db.addActor(robert);
        db.addActor(novice);

        Movie movie1 = new Movie("Одного разу в Голлівуді");
        Movie movie2 = new Movie("Початок");
        Movie movie3 = new Movie("Оппенгеймер");

        db.addMovie(movie1);
        db.addMovie(movie2);
        db.addMovie(movie3);

        movie1.addActor(leo);
        movie1.addActor(brad);
        movie1.addActor(margot);

        movie2.addActor(leo);
        movie2.addActor(cillian);

        movie3.addActor(cillian);
        movie3.addActor(robert);

        System.out.println("Лабораторна робота №8 (Варіант 8)");
        System.out.println();

        boolean hasNoMovies = db.hasActorWithoutMovies();
        System.out.println("1. Є актор без фільмів: " + (hasNoMovies ? "так" : "ні"));

        Set<Actor> coActors = db.getCoActors(leo);
        System.out.println("2. Актори, які грали з " + leo.getName() + ": " + coActors);

        Movie maxMovie = db.findMovieWithMaxActors();
        if (maxMovie != null) {
            System.out.println("3. Фільм з найбільшою кількістю акторів: \""
                    + maxMovie.getTitle() + "\" (" + maxMovie.getActors().size() + ")");
        }

        System.out.println();
        Movie found = db.findMovieByTitle("Початок");
        System.out.println("4. Пошук фільму за назвою (HashMap): "
                + (found != null ? found.getTitle() + " -> " + found.getActors() : "не знайдено"));

        Map<Actor, Integer> counts = db.getActorMovieCounts();
        System.out.println("5. Кількість фільмів кожного актора (HashMap):");
        for (Map.Entry<Actor, Integer> entry : counts.entrySet()) {
            System.out.println("   " + entry.getKey() + ": " + entry.getValue());
        }
    }
}
