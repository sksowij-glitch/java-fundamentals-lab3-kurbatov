# Лабораторна робота №8
**Тема:** Колекції. Списки  
**Виконав:** студент групи ЦК-41 Курбатов Володимир  
**Варіант:** 8  

---

## Зміст
1. [Опис завдань 8-го варіанту](#опис-завдань-8-го-варіанту)
2. [Пояснення та вихідний код](#пояснення-та-вихідний-код)
   - [`Actor.java`](#actorjava)
   - [`Movie.java`](#moviejava)
   - [`MovieDatabase.java`](#moviedatabasejava)
   - [`Main.java`](#mainjava)
3. [Результати виконання програми](#результати-виконання-програми)
4. [Відповіді на контрольні запитання](#відповіді-на-контрольні-запитання)

---

## Опис завдань 8-го варіанту

Відповідно до таблиці варіантів (варіант 8):
* **Номер завдання:** 3 («База даних про кіно»)
* **Класи:**
  - **База даних про кіно** (`MovieDatabase`): список усіх фільмів, список усіх акторів;
  - **Фільм** (`Movie`): назва, список акторів, які знялись у фільмі;
  - **Актор** (`Actor`): ім'я, список фільмів, у яких зіграв актор.
* **Задачі та методи перегляду колекцій:**
  1. **Задача 1:** Визначити, чи є актор, який не зіграв у жодному фільмі — **а) нетипізований ітератор** (`Iterator`).
  2. **Задача 2:** Скласти список акторів, з якими коли-небудь в одному фільмі грав заданий актор — **c) типізований цикл «for-each»**.
  3. **Задача 3:** Знайти фільм з найбільшою кількістю акторів — **b) типізований ітератор** (`Iterator<Movie>`).

### Вимоги до реалізації:
1. Усі списки створені за допомогою колекцій `List` та `ArrayList` (без використання масивів).
2. Усі списки типізовані (`List<Actor>`, `List<Movie>`).
3. Для кожної задачі застосовано відповідний метод обходу за таблицею варіантів.

---

## Пояснення та вихідний код

Усі файли розміщені в пакеті `lab08`. Код написаний просто й зрозуміло з опорою на структуру [`lab07/`](../lab07/), без зайвих ускладнень:
* [`Actor.java`](Actor.java) — клас актора з ім'ям та списком його фільмів (`movies`).
* [`Movie.java`](Movie.java) — клас фільму з назвою та списком акторів (`actors`); метод `addActor(Actor actor)` одразу додає фільм і у список актора.
* [`MovieDatabase.java`](MovieDatabase.java) — база даних, що зберігає списки фільмів та акторів і містить методи для розв'язання всіх трьох задач.
* [`Main.java`](Main.java) — головний клас, у якому створюються тестові актори й фільми та виводяться результати роботи.

### `Actor.java`
```java
package lab08;

import java.util.ArrayList;
import java.util.List;

public class Actor {
    private String name;
    private List<Movie> movies;

    public Actor(String name) {
        this.name = name;
        this.movies = new ArrayList<Movie>();
    }

    public String getName() {
        return name;
    }

    public List<Movie> getMovies() {
        return movies;
    }

    public void addMovie(Movie movie) {
        if (!movies.contains(movie)) {
            movies.add(movie);
        }
    }

    @Override
    public String toString() {
        return name;
    }
}
```

### `Movie.java`
```java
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
```

### `MovieDatabase.java`
```java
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
```

### `Main.java`
```java
package lab08;

import java.util.List;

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

        List<Actor> coActors = db.getCoActors(leo);
        System.out.println("2. Актори, які грали з " + leo.getName() + ": " + coActors);

        Movie maxMovie = db.findMovieWithMaxActors();
        if (maxMovie != null) {
            System.out.println("3. Фільм з найбільшою кількістю акторів: \""
                    + maxMovie.getTitle() + "\" (" + maxMovie.getActors().size() + ")");
        }
    }
}
```

---

## Результати виконання програми

```text
Лабораторна робота №8 (Варіант 8)

1. Є актор без фільмів: так
2. Актори, які грали з Леонардо Ді Капріо: [Бред Пітт, Марго Роббі, Кілліан Мерфі]
3. Фільм з найбільшою кількістю акторів: "Одного разу в Голлівуді" (3)
```

---

## Відповіді на контрольні запитання

### 1. Для чого призначений Collections Framework?
Java Collections Framework (JCF) — це набір інтерфейсів, класів і готових алгоритмів у пакеті `java.util` для зручного зберігання та обробки груп об'єктів. Він дозволяє не писати власні динамічні структури даних з нуля, забезпечує єдині правила роботи з різними колекціями та контроль типів.

### 2. В чому полягає різниця між масивами та колекціями?
* **Розмір:** у масиву довжина фіксована при створенні, а колекція динамічно змінює розмір.
* **Типи елементів:** масив може зберігати як примітиви (`int`, `double`), так і об'єкти; колекції працюють лише з об'єктами (для примітивів потрібні обгортки `Integer`, `Double`).
* **Можливості:** масив має лише `length` і доступ за індексом `[]`, тоді як колекції надають методи `add`, `remove`, `contains`, `size`, ітератори, сортування тощо.

### 3. Які особливі властивості є у списків порівняно з іншими типами колекцій?
Список (`List`) — це впорядкована колекція:
1. Зберігає порядок додавання елементів.
2. Дозволяє звертатися, вставляти та видаляти елементи за індексом (`get`, `set`, `add`, `remove`).
3. Може містити однакові елементи (дублікати) та `null`, на відміну від `Set`.

### 4. Чим списки відрізняються від масивів?
* Список автоматично розширюється при додаванні нових елементів, а масив має сталу довжину.
* Список — це об'єктний інтерфейс з різними реалізаціями (`ArrayList`, `LinkedList`) і підтримкою Generics, а масив — вбудована мовна конструкція.
* У типізованих списках помилки типів виявляються ще під час компіляції.

### 5. Чим ArrayList відрізняється від LinkedList? Який з них у яких випадках краще використовувати?
* **`ArrayList`** зберігає елементи у внутрішньому динамічному масиві `Object[]`:
  - швидкий доступ за індексом — $O(1)$;
  - повільна вставка/видалення на початку або в середині через зсув елементів — $O(n)$;
  - краще використовувати, коли часто потрібно читати елементи за індексом або додавати в кінець.
* **`LinkedList`** побудований як двозв'язний список вузлів (`prev` і `next`):
  - швидке додавання та видалення на початку і в кінці — $O(1)$;
  - повільний доступ за індексом — $O(n)$, і більше витрат пам'яті на посилання;
  - краще використовувати як чергу/стек або при частих вставках/видаленнях на краях списку.

### 6. Що таке Iterator? В чому полягають переваги використання ітератора у порівнянні з класичним циклом `for (int i=0; i<collection.size(); i++)`?
**`Iterator`** — це інтерфейс для послідовного обходу елементів будь-якої колекції за допомогою методів `hasNext()`, `next()` та `remove()`.
* **Переваги:**
  1. Працює з усіма колекціями, навіть тими, де немає індексів (наприклад, `Set`).
  2. Для `LinkedList` обхід ітератором працює за $O(n)$, тоді як цикл `for` із `get(i)` — за $O(n^2)$.
  3. Дозволяє безпечно видаляти поточний елемент під час перебору через `it.remove()` без `ConcurrentModificationException`.

### 7. Що таке типізовані та нетипізовані колекції?
* **Нетипізовані:** створюються без вказання типу в `<>` (наприклад, `List list = new ArrayList();`). Елементи зберігаються як `Object`, тому при отриманні потрібне явне приведення типу, що може призвести до `ClassCastException` під час виконання.
* **Типізовані (Generics):** вказується конкретний тип елементів (наприклад, `List<Actor> list = new ArrayList<Actor>();`). Компілятор перевіряє типи наперед, і приведення типів не потрібне.

### 8. Для чого потрібен інтерфейс RandomAccess?
`RandomAccess` — це маркерний інтерфейс без методів. Він показує стандартним алгоритмам (`Collections.binarySearch`, `Collections.shuffle`), що колекція підтримує швидкий доступ за індексом за $O(1)$ (як `ArrayList`). Якщо `RandomAccess` реалізований, алгоритм перебирає елементи через `get(i)`, інакше використовує ітератор (як для `LinkedList`).

### 9. Чим Collection відрізняється від Collections?
* **`Collection`** — це **інтерфейс**, базовий для колекцій (`List`, `Set`, `Queue`), який задає методи `add`, `remove`, `size`, `iterator` тощо.
* **`Collections`** — це **утилітарний клас** зі статичними методами для обробки колекцій (`sort()`, `reverse()`, `max()`, `min()` тощо).
