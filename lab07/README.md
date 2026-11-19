# Лабораторна робота №7
**Тема:** Колекції. Списки  
**Виконав:** студент групи ЦК-41 Курбатов Володимир  
**Варіант:** 8  

---

## Зміст
1. [Опис завдань 8-го варіанту](#опис-завдань-8-го-варіанту)
2. [Структура класів та архітектура](#структура-класів-та-архітектура)
3. [Вихідний код класів](#вихідний-код-класів)
   - [`Actor.java`](#actorjava)
   - [`Movie.java`](#moviejava)
   - [`MovieDatabase.java`](#moviedatabasejava)
   - [`Main.java`](#mainjava)
4. [Результати виконання програми](#результати-виконання-програми)
5. [Відповіді на контрольні запитання](#відповіді-на-контрольні-запитання)

---

## Опис завдань 8-го варіанту

Відповідно до таблиці варіантів (варіант 8):
* **Номер завдання:** 3 («База даних про кіно»)
* **Класи:**
  - **База даних про кіно** (`MovieDatabase`): список усіх фільмів, список усіх акторів;
  - **Фільм** (`Movie`): назва, список акторів, які знялись у фільмі;
  - **Актор** (`Actor`): ім'я, список фільмів, у яких зіграв актор.
* **Задачі та методи ітерації колекцій:**
  1. **Задача 1:** Визначити, чи є актор, який не зіграв у жодному фільмі.  
     *Застосовано метод:* **а) нетипізований ітератор** (`Iterator`).
  2. **Задача 2:** Скласти список акторів, з якими коли-небудь в одному фільмі грав заданий актор.  
     *Застосовано метод:* **c) типізований цикл «for-each»** (`for (Type x : list)`).
  3. **Задача 3:** Знайти фільм з найбільшою кількістю акторів.  
     *Застосовано метод:* **b) типізований ітератор** (`Iterator<Movie>`).

### Вимоги до реалізації:
1. Заборонено використовувати масиви (`[]`), списки створено виключно через Collection Framework (`List`, `ArrayList`).
2. Усі списки є типізованими (`List<Actor>`, `List<Movie>`).
3. Використано зазначені в табл. 1 способи обходу для кожної задачі.

---

## Структура класів та архітектура

Усі файли розміщені в пакеті `lab07`:
* [`Actor.java`](Actor.java) — модель актора з двостороннім зв'язком зі списком фільмів; перевизначено `equals` та `hashCode` для коректної перевірки дублікатів через `contains()`.
* [`Movie.java`](Movie.java) — модель фільму; метод `addActor(Actor actor)` автоматично підтримує узгодженість зв'язку (додає фільм до актора).
* [`MovieDatabase.java`](MovieDatabase.java) — сховище колекцій фільмів і акторів, яке містить методи розв'язання трьох завдань за варіантом.
* [`Main.java`](Main.java) — точка входу, що ініціалізує тестові дані та демонструє виклики методів з форматованим виводом.

---

## Вихідний код класів

### `Actor.java`
```java
package lab07;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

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
```

### `Movie.java`
```java
package lab07;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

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
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Movie movie = (Movie) o;
        return Objects.equals(title, movie.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title);
    }

    @Override
    public String toString() {
        return title;
    }
}
```

### `MovieDatabase.java`
```java
package lab07;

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
            Movie currentMovie = it.next();
            if (currentMovie.getActors().size() > maxMovie.getActors().size()) {
                maxMovie = currentMovie;
            }
        }
        return maxMovie;
    }
}
```

### `Main.java`
```java
package lab07;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("Лабораторна робота №7 (Варіант 8): Колекції. Списки");
        System.out.println("Виконав: студент групи ЦК-41 Курбатов Володимир");
        System.out.println("==================================================\n");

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

        System.out.println("##################################################");
        System.out.println("# Задача 1: Чи є актор, який не зіграв у жодному фільмі?");
        System.out.println("# (Спосіб: а - нетипізований ітератор)           #");
        System.out.println("##################################################");
        boolean hasActorWithoutMovies = db.hasActorWithoutMovies();
        System.out.println("Результат: " + (hasActorWithoutMovies 
                ? "Так, у базі є актор без фільмів (" + novice.getName() + ")." 
                : "Ні, усі актори мають хоча б одну роль."));
        System.out.println();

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
```

---

## Результати виконання програми

```text
==================================================
Лабораторна робота №7 (Варіант 8): Колекції. Списки
Виконав: студент групи ЦК-41 Курбатов Володимир
==================================================

##################################################
# Задача 1: Чи є актор, який не зіграв у жодному фільмі?
# (Спосіб: а - нетипізований ітератор)           #
##################################################
Результат: Так, у базі є актор без фільмів (Тарас Початківець).

##################################################
# Задача 2: Актори, з якими коли-небудь в одному фільмі грав заданий актор
# (Спосіб: c - типізований цикл for-each)        #
##################################################
Цільовий актор: Леонардо Ді Капріо
Знайдені колеги по знімальному майданчику (3):
 - Бред Пітт
 - Марго Роббі
 - Кілліан Мерфі

##################################################
# Задача 3: Знайти фільм з найбільшою кількістю акторів
# (Спосіб: b - типізований ітератор)             #
##################################################
Фільм з найбільшим кастом: "Одного разу в Голлівуді"
Кількість акторів у фільмі: 3
Список акторів: [Леонардо Ді Капріо, Бред Пітт, Марго Роббі]
==================================================
```

---

## Відповіді на контрольні запитання

### 1. Для чого призначений Collections Framework?
Java Collections Framework (JCF) — це уніфікована архітектура, що містить інтерфейси, класи реалізації та стандартні алгоритми для зберігання й маніпулювання групами об'єктів. Він звільняє розробника від створення власних динамічних структур даних з нуля, забезпечує високу продуктивність, стандартні протоколи взаємодії та безпеку типів.

### 2. В чому полягає різниця між масивами та колекціями?
* **Розмір:** масиви мають фіксовану довжину, визначену при виділенні пам'яті. Колекції динамічно масштабуються (автоматично збільшуються чи зменшуються за потребою).
* **Типи елементів:** масиви можуть безпосередньо містити примітивні типи (`int`, `double` тощо) та посилання на об'єкти. Колекції зберігають лише об'єкти (для примітивів використовується обгортка `Integer`, `Double`).
* **Функціональність:** масиви мають лише поле `length` і доступ за квадратними дужками `[]`. Колекції надають багатий API: `add`, `remove`, `contains`, `clear`, ітератори, готові сортування тощо.

### 3. Які особливі властивості є у списків порівняно з іншими типами колекцій?
Список (`List`) — це індексована впорядкована послідовність:
1. Зберігає точний порядок вставки елементів.
2. Надає прямий доступ до елементів за числовим індексом (`get(i)`, `set(i, element)`).
3. Допускає наявність однакових елементів (дублікатів) та кількох значень `null` (на відміну від множин `Set`).

### 4. Чим списки відрізняються від масивів?
* Списки автоматично збільшують місткість при додаванні елементів, тоді як розмір масиву незмінний.
* Список — це гнучкий об'єктний інтерфейс з поліморфними реалізаціями (`ArrayList`, `LinkedList`), тоді як масив є вбудованою низькорівневою структурою платформи Java.
* Списки інтегровані з Generics на рівні інтерфейсів компілятора та підтримують ітератори.

### 5. Чим ArrayList відрізняється від LinkedList? Який з них у яких випадках краще використовувати?
* **`ArrayList`** спирається на внутрішній динамічний масив `Object[]`:
  - *Плюси:* константний і миттєвий доступ за індексом $O(1)$.
  - *Мінуси:* повільна вставка та видалення в середині або на початку списку $O(n)$ через необхідність зсуву масиву.
  - *Використання:* коли переважають операції читання та випадкового доступу.
* **`LinkedList`** реалізовано як двозв'язний вузловий список (`Node` з посиланнями `prev` та `next`):
  - *Плюси:* константний час вставки та видалення на початку або в кінці $O(1)$.
  - *Мінуси:* лінійний доступ до елементів за індексом $O(n)$, більші накладні витрати пам'яті на кожен вузол.
  - *Використання:* коли часто виконується модифікація на краях колекції, або коли список використовується як черга (`Queue`) чи стек.

### 6. Що таке Iterator? В чому полягають переваги використання ітератора у порівнянні з класичним циклом `for (int i=0; i<collection.size(); i++)`?
**`Iterator`** — це поведінковий шаблон проектування та інтерфейс у Java, що інкапсулює логіку послідовного проходження колекцією.
* **Переваги:**
  1. *Абстракція та універсальність:* ітератор дозволяє перебирати будь-яку колекцію (включаючи `Set` чи `Queue`, де індексів взагалі немає).
  2. *Швидкість на зв'язаних структурах:* для `LinkedList` цикл `for` з `get(i)` має катастрофічну складність $O(n^2)$, тоді як ітератор обходить його за лінійний час $O(n)$.
  3. *Безпечне видалення:* дозволяє видаляти поточний елемент безпосередньо під час обходу методом `it.remove()`, не викликаючи `ConcurrentModificationException`.

### 7. Що таке типізовані та нетипізовані колекції?
* **Нетипізовані (raw types):** колекції без параметризації типу (наприклад, `ArrayList list = new ArrayList();`). Елементи зберігаються як `Object`, що потребує ручного приведення типів `(Actor) list.get(i)` і загрожує винятком `ClassCastException` під час виконання програми.
* **Типізовані (Generics):** колекції з оголошенням типу в кутових дужках (наприклад, `List<Actor> list = new ArrayList<Actor>();`). Забезпечують контроль типів під час компіляції програми (compile-time safety), унеможливлюють випадкове додавання об'єктів сторонніх типів і позбавляють від потреби писати явне приведення типів.

### 8. Для чого потрібен інтерфейс RandomAccess?
`RandomAccess` — це інтерфейс-маркер без методів. Він слугує міткою для бібліотечних алгоритмів (наприклад, `Collections.binarySearch`, `Collections.shuffle`), позначаючи, що колекція підтримує швидкий довільний доступ до довільного індексу за $O(1)$ (як `ArrayList`). Якщо клас підтримує `RandomAccess`, алгоритм обирає швидкий індексний цикл, інакше — переходить на ітератор, запобігаючи деградації швидкодії.

### 9. Чим Collection відрізняється від Collections?
* **`Collection`** — кореневий **інтерфейс** бібліотеки колекцій Java, що задає базовий контракт для всіх контейнерів даних (`add`, `remove`, `size`, `iterator`).
* **`Collections`** — службовий **утилітарний клас**, що складається виключно зі статичних методів для обробки та перетворення існуючих колекцій (`Collections.sort()`, `Collections.reverse()`, `Collections.max()`, створення немодифікованих або синхронізованих обгорток). Його екземпляр створити неможливо.
