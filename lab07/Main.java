package lab07;

import java.util.List;

/**
 * Лабораторна робота №7
 * Тема: Колекції. Списки
 * Студент: Курбатов Володимир (група ЦК-41)
 * Варіант: 8 (Завдання 3: База даних про кіно)
 *
 * Відповідність варіанту 8:
 * - Задача 1 (чи є актор без фільмів): а) нетипізований ітератор
 * - Задача 2 (список колег-акторів): c) типізований цикл «for-each»
 * - Задача 3 (фільм з найбільшою кількістю акторів): b) типізований ітератор
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("Лабораторна робота №7 (Варіант 8): Колекції. Списки");
        System.out.println("Виконав: студент групи ЦК-41 Курбатов Володимир");
        System.out.println("==================================================\n");

        MovieDatabase db = new MovieDatabase();

        // -------------------------------------------------------------
        // 1. Створення тестових акторів
        // -------------------------------------------------------------
        Actor leo = new Actor("Леонардо Ді Капріо");
        Actor brad = new Actor("Бред Пітт");
        Actor margot = new Actor("Марго Роббі");
        Actor cillian = new Actor("Кілліан Мерфі");
        Actor robert = new Actor("Роберт Дауні мол.");
        Actor novice = new Actor("Тарас Початківець"); // Актор без жодного фільму

        db.addActor(leo);
        db.addActor(brad);
        db.addActor(margot);
        db.addActor(cillian);
        db.addActor(robert);
        db.addActor(novice);

        // -------------------------------------------------------------
        // 2. Створення фільмів
        // -------------------------------------------------------------
        Movie movie1 = new Movie("Одного разу в Голлівуді");
        Movie movie2 = new Movie("Початок");
        Movie movie3 = new Movie("Оппенгеймер");

        db.addMovie(movie1);
        db.addMovie(movie2);
        db.addMovie(movie3);

        // -------------------------------------------------------------
        // 3. Додавання акторів до фільмів
        // -------------------------------------------------------------
        movie1.addActor(leo);
        movie1.addActor(brad);
        movie1.addActor(margot); // 3 актори

        movie2.addActor(leo);
        movie2.addActor(cillian); // 2 актори

        movie3.addActor(cillian);
        movie3.addActor(robert);  // 2 актори

        // -------------------------------------------------------------
        // 4. Демонстрація виконання задач
        // -------------------------------------------------------------

        // Задача 1 (нетипізований ітератор)
        System.out.println("##################################################");
        System.out.println("# Задача 1: Чи є актор, який не зіграв у жодному фільмі?");
        System.out.println("# (Спосіб: а - нетипізований ітератор)           #");
        System.out.println("##################################################");
        boolean hasActorWithoutMovies = db.hasActorWithoutMovies();
        System.out.println("Результат: " + (hasActorWithoutMovies 
                ? "Так, у базі є актор без фільмів (" + novice.getName() + ")." 
                : "Ні, усі актори мають хоча б одну роль."));
        System.out.println();

        // Задача 2 (типізований цикл for-each)
        System.out.println("##################################################");
        System.out.println("# Задача 2: Актори, з якими коли-небудь в одному фільмі грав заданий актор");
        System.out.println("# (Спосіб: c - типізований цикл for-each)        #");
        System.out.println("##################################################");
        System.out.println("Цільовий актор: " + leo.getName());
        List<Actor> colleagues = db.getCoActors(leo);
        System.out.println("Знайдені колеги по знімальному майданчику (" + colleagues.size() + "):");
        for (Actor colleague : colleagues) {
            System.out.println(" - " + colleague.getName());
        }
        System.out.println();

        // Задача 3 (типізований ітератор)
        System.out.println("##################################################");
        System.out.println("# Задача 3: Знайти фільм з найбільшою кількістю акторів");
        System.out.println("# (Спосіб: b - типізований ітератор)             #");
        System.out.println("##################################################");
        Movie maxMovie = db.findMovieWithMaxActors();
        if (maxMovie != null) {
            System.out.println("Фільм з найбільшим кастом: \"" + maxMovie.getTitle() + "\"");
            System.out.println("Кількість акторів у фільмі: " + maxMovie.getActors().size());
            System.out.println("Список акторів: " + maxMovie.getActors());
        }
        System.out.println("==================================================");
    }
}
