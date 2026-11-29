package lab06;

/**
 * Лабораторна робота №6 (Тема: String)
 * Варіант 8. Завдання №2 (№9 за таблицею завдань).
 * Студент: Курбатов Володимир (група ЦК-41)
 *
 * Умова:
 * Об’єкт String представляє собою речення, що містить слова (складаються з літер a-z, A-Z),
 * цілі числа (складаються з цифр 0-9), та комбінації літер та цифр.
 * Підрахувати кількість комбінацій літер та цифр.
 *
 * Приклад:
 * Аргумент: "The user with the nickname koala757677 this month wrote 3 times more comments than the user with the nickname croco181dile920 4 months ago"
 * Результат: 2
 */
public class Task9 {

    /**
     * Підраховує кількість слів у реченні, які є комбінаціями літер і цифр.
     *
     * @param sentence речення для аналізу
     * @return кількість комбінацій літер і цифр
     * @throws NullPointerException якщо sentence == null
     * @throws IllegalArgumentException якщо рядок sentence порожній або містить лише пробіли
     */
    public static int countAlphanumericWords(String sentence) {
        // Перевірка аргументів за вимогами лабораторної роботи
        if (sentence == null) {
            throw new NullPointerException("Рядок не може бути null!");
        }

        if (sentence.trim().isEmpty()) {
            throw new IllegalArgumentException("Рядок не повинен бути порожнім!");
        }

        // Розбиваємо речення на слова за пробільними символами (split)
        String[] words = sentence.split("\\s+");
        int count = 0;

        for (String word : words) {
            if (isCombination(word)) {
                count++;
            }
        }

        return count;
    }

    /**
     * Допоміжний метод: перевіряє, чи містить слово
     * хоча б одну літеру та хоча б одну цифру.
     *
     * @param word окреме слово
     * @return true, якщо слово містить і літери, і цифри
     */
    public static boolean isCombination(String word) {
        boolean hasLetter = false;
        boolean hasDigit = false;

        // Переводимо у нижній регістр (toLowerCase), щоб спростити перевірку літер
        String lowerWord = word.toLowerCase();

        // Посимвольний аналіз за допомогою toCharArray()
        for (char c : lowerWord.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                hasLetter = true;
            } else if (c >= '0' && c <= '9') {
                hasDigit = true;
            }
        }

        // Слово є комбінацією лише тоді, коли присутні обидва типи символів
        return hasLetter && hasDigit;
    }

