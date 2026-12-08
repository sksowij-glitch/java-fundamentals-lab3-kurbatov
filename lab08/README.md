# Лабораторна робота №8
**Тема:** Колекції. Множина `HashSet`. Асоціативні масиви `Map`  
**Виконав:** студент групи ЦК-41 Курбатов Володимир  
**Варіант:** 8  

---

## Зміст
1. [Опис завдання](#опис-завдання)
2. [Пояснення та вихідний код](#пояснення-та-вихідний-код)
   - [`Actor.java`](#actorjava)
   - [`Movie.java`](#moviejava)
   - [`MovieDatabase.java`](#moviedatabasejava)
   - [`Main.java`](#mainjava)
3. [Результати виконання програми](#результати-виконання-програми)
4. [Відповіді на контрольні запитання](#відповіді-на-контрольні-запитання)

---

## Опис завдання

Робота базується на реалізації лабораторної роботи №7 ([`lab07/`](../lab07/), варіант 8 — завдання 3 «База даних про кіно») з такими змінами:
1. Усі списки `List` (`ArrayList`) у класах `Actor`, `Movie` та `MovieDatabase` замінено на множини `Set` (`HashSet`).
2. У класах `Actor` та `Movie` перевизначено методи `equals(Object o)` і `hashCode()`, що необхідно для коректного зберігання об'єктів у `HashSet` та використання як ключів у `HashMap`.
3. Збережено вимоги 8-го варіанта до способів обходу колекцій:
   - **Задача 1** (`hasActorWithoutMovies`): чи є актор без фільмів — **а) нетипізований ітератор** (`Iterator`).
   - **Задача 2** (`getCoActors`): множина акторів, з якими грав заданий актор — **c) типізований цикл `for-each`**.
   - **Задача 3** (`findMovieWithMaxActors`): фільм з найбільшою кількістю акторів — **b) типізований ітератор** (`Iterator<Movie>`).
4. Додано нову функціональність предметної області з використанням асоціативного масиву `Map` (`HashMap`):
   - **Пошук фільму за назвою** (`findMovieByTitle(String title)`) через `Map<String, Movie>` (`HashMap`);
   - **Підрахунок кількості фільмів для кожного актора** (`getActorMovieCounts()`) через `Map<Actor, Integer>` (`HashMap`).

---

## Пояснення та вихідний код

Усі файли розміщено в пакеті `lab08`:
* [`Actor.java`](Actor.java) — модель актора з множиною `Set<Movie> movies`, перевизначеними `equals`, `hashCode` (за полем `name`) та `toString`.
* [`Movie.java`](Movie.java) — модель фільму з множиною `Set<Actor> actors`, перевизначеними `equals`, `hashCode` (за полем `title`) та `toString`.
* [`MovieDatabase.java`](MovieDatabase.java) — база даних фільмів і акторів на основі `HashSet` і `HashMap`.
* [`Main.java`](Main.java) — тестовий запуск усіх 3 задач варіанта 8 та додаткових методів на `HashMap`.

### `Actor.java`
```java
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
```

### `Movie.java`
```java
package lab08;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Movie {
    private String title;
    private Set<Actor> actors;

    public Movie(String title) {
        this.title = title;
        this.actors = new HashSet<Actor>();
    }

    public String getTitle() {
        return title;
    }

    public Set<Actor> getActors() {
        return actors;
    }

    public void addActor(Actor actor) {
        if (actors.add(actor)) {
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
```

### `Main.java`
```java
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
```

---

## Результати виконання програми

```text
Лабораторна робота №8 (Варіант 8)

1. Є актор без фільмів: так
2. Актори, які грали з Леонардо Ді Капріо: [Марго Роббі, Кілліан Мерфі, Бред Пітт]
3. Фільм з найбільшою кількістю акторів: "Одного разу в Голлівуді" (3)

4. Пошук фільму за назвою (HashMap): Початок -> [Кілліан Мерфі, Леонардо Ді Капріо]
5. Кількість фільмів кожного актора (HashMap):
   Марго Роббі: 1
   Кілліан Мерфі: 2
   Бред Пітт: 1
   Роберт Дауні мол.: 1
   Тарас Початківець: 0
   Леонардо Ді Капріо: 2
```

---

## Відповіді на контрольні запитання

### 1. Чим інтерфейс `Set` відрізняється від інтерфейсів `Collection` та `List`?
* **`Collection`** — загальний кореневий інтерфейс для колекцій, що не забороняє дублікати і не гарантує порядку чи індексації.
* **`Set`** успадковує `Collection`, але гарантує **унікальність елементів** (у множині не може бути двох елементів `e1` і `e2`, для яких `e1.equals(e2)` повертає `true`, а також не більше одного `null`).
* На відміну від **`List`**, `Set` не має числових індексів (`get(i)`, `set(i, e)`) і не зберігає порядок вставки (за винятком окремих реалізацій, як-от `LinkedHashSet`).

### 2. Чим `HashSet` відрізняється від `TreeSet`?
* **`HashSet`** базується на хеш-таблиці (`HashMap` всередині). Не гарантує жодного порядку елементів, вимагає перевизначення `equals()` і `hashCode()`, допускає один `null`, виконує `add`/`remove`/`contains` у середньому за $O(1)$.
* **`TreeSet`** базується на червоно-чорному дереві (`TreeMap` всередині). Зберігає елементи **відсортованими** (через `Comparable` або `Comparator`), не допускає `null`, виконує основні операції за $O(\log n)$.

### 3. Що таке хешування, хеш, хеш-код, хеш-функція?
* **Хешування** — це перетворення даних довільного розміру на фіксоване числове значення для швидкого пошуку та порівняння.
* **Хеш-функція** — алгоритм/метод (у Java `hashCode()`), що приймає об'єкт і обчислює для нього число.
* **Хеш (хеш-код)** — саме ціле число (`int`), яке повертає хеш-функція і яке використовується для визначення комірки (bucket) у хеш-таблиці.

### 4. Яким вимогам має відповідати коректна хеш-функція?
Згідно з контрактом `Object.hashCode()` у Java:
1. **Детермінованість (узгодженість):** при повторному виклику `hashCode()` для одного й того самого незміненого об'єкта результат має бути однаковим протягом виконання програми.
2. **Зв'язок з `equals()`:** якщо `a.equals(b) == true`, то обов'язково `a.hashCode() == b.hashCode()`.
3. Якщо `a.equals(b) == false`, хеш-коди не зобов'язані бути різними (можливі колізії), але бажано, щоб вони відрізнялися для кращої швидкодії.

### 5. Які властивості притаманні хорошій хеш-функції?
* **Швидкість обчислення** (працює за сталий час, залежить лише від суттєвих полів).
* **Рівномірний розподіл значень** (мінімізує кількість колізій, щоб елементи рівномірно розподілялися по бакетах хеш-таблиці).
* **Використання всіх значущих полів**, що беруть участь в `equals()`.

### 6. Яким критеріям мають відповідати об'єкти для того, щоб посилання на них можна було зберігати у `HashSet`?
1. Мають коректно реалізовувати контракт методів **`equals(Object)`** і **`hashCode()`**.
2. Поля об'єкта, що беруть участь в обчисленні `hashCode()` та `equals()`, бажано робити **незмінними (імутабельними)** на час перебування об'єкта в множині.

### 7. Які є переваги/недоліки використання `HashSet` у порівнянні з `TreeSet`?
* **Переваги `HashSet`:**
  - значно швидші операції пошуку, вставки та видалення — $O(1)$ у середньому проти $O(\log n)$ у `TreeSet`;
  - не вимагає реалізації `Comparable` чи передачі `Comparator`;
  - дозволяє зберігати `null`.
* **Недоліки `HashSet`:**
  - не підтримує відсортований порядок елементів;
  - не має методів навігації по діапазонах (`first()`, `last()`, `subSet()`, `ceiling()` тощо);
  - може потребувати перехешування (`rehash`) при зростанні розміру.

### 8. Чим поняття `size` відрізняється від `capacity`? Чи може `size` бути більшим за `capacity`? Чи може `capacity` бути більшим за `size`?
* **`size`** — фактична кількість елементів, які зараз зберігаються у колекції.
* **`capacity`** — місткість внутрішнього масиву бакетів (кількість комірок хеш-таблиці).
* **`capacity` може бути більшою за `size`** — це стандартна ситуація (наприклад, створено `HashSet` зі стартовою `capacity = 16`, а додано лише 3 елементи).
* **`size` зазвичай не перевищує `capacity` у `HashSet`/`HashMap`**, оскільки при досягненні порогу `capacity * loadFactor` відбувається розширення таблиці (`resize` удвічі). Теоретично `size > capacity` може виникнути лише якщо задати `loadFactor > 1.0f` (тоді в один бакет потрапляє кілька елементів у вигляді списку або дерева до того, як таблиця розшириться).

### 9. Що таке `load factor` та на що і як він впливає?
**`load factor` (коефіцієнт заповнення)** — дробове число (за замовчуванням у Java `0.75f`), яке визначає, наскільки може бути заповнена хеш-таблиця перед автоматичним збільшенням її місткості (`threshold = capacity * loadFactor`).
* **Малий `load factor`** (наприклад, `0.25`): менше колізій і швидший пошук, але більше витрат пам'яті та частіше перехешування.
* **Великий `load factor`** (наприклад, `0.95` або `> 1`): економиться пам'ять, але частіше виникають колізії і сповільнюється доступ. Значення `0.75` — оптимальний компроміс між часом і пам'яттю.

### 10. Що таке асоціативний масив? Чим ключ відрізняється від значення?
**Асоціативний масив (`Map`)** — структура даних, яка зберігає пари **«ключ — значення»** (`key -> value`).
* **Ключ (`key`)** — унікальний ідентифікатор, за яким виконується пошук, вставка чи видалення елемента.
* **Значення (`value`)** — дані, що прив'язані до конкретного ключа.

### 11. Чи може в асоціативному масиві зберігатись кілька однакових ключів або однакових значень?
* **Однакових ключів — ні:** кожен ключ у `Map` унікальний; при спробі покласти інше значення з уже існуючим ключем (`put(k, v2)`) старе значення перезаписується новим.
* **Однакових значень — так:** різні ключі можуть вказувати на однакові (або рівні за `equals`) значення.

### 12. До яких наслідків може привести зберігання неімутабельних (мутабельних) об'єктів у `HashSet`, у `HashMap` в якості ключа та у `HashMap` в якості значення?
* **У `HashSet` або як ключ у `HashMap`:** якщо змінити поля об'єкта, від яких залежить `hashCode()` / `equals()`, уже після додавання його в колекцію, зміниться його хеш-код, але сам об'єкт залишиться у старому бакеті. У результаті `contains(obj)`, `get(obj)` і `remove(obj)` **не зможуть знайти цей об'єкт** (він «загубиться» в таблиці і спричинить витік пам'яті).
* **Як значення у `HashMap`:** зміна об'єкта-значення **не ламає пошук** у `HashMap`, бо пошук і хешування виконуються лише за ключем (але сам змінений стан буде видно через посилання всім, хто отримає це значення).

### 13. Чи можуть об'єкти без інтерфейсу `Comparable` зберігатись у `TreeMap`?
**Так, можуть**, але тільки як **значення** (завжди), або як **ключі** — за умови, що під час створення `TreeMap` у конструктор передано зовнішній **`Comparator`** (`new TreeMap<>(comparator)`). Якщо ж `TreeMap` створено без `Comparator`, то при додаванні ключа без `Comparable` виникне виняток `ClassCastException`.

### 14. Чи можуть об'єкти без інтерфейсу `Comparable` зберігатись у `HashMap`? Чи взагалі впливає на щось наявність у об'єктів інтерфейсу `Comparable` при зберіганні у `HashMap`?
* **Так, можуть** вільно зберігатися і як ключі, і як значення, адже `HashMap` базується на `hashCode()` та `equals()`, а не на порівнянні порядку.
* **Наявність `Comparable` у ключів впливає лише у специфічному випадку колізій (з Java 8+):** коли в одному бакеті накопичується багато ключів із різними об'єктами (кількість досягає `TREEIFY_THRESHOLD = 8` і таблиця достатньо велика), `HashMap` перетворює зв'язний список у цьому бакеті на **червоно-чорне дерево**. Якщо ключі реалізують `Comparable`, `HashMap` використовує `compareTo()` для впорядкування вузлів у дереві бакета за $O(\log k)$, що ще сильніше прискорює розв'язання колізій; якщо ні — використовує `System.identityHashCode()` як запасний порядок.
