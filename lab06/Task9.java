package lab09;

/**
 * Лабораторна робота №9 (Тема: String)
 * Варіант 8. Завдання №2 (№9 за таблицею).
 * Виконав: студент групи ЦК-41 Курбатов Володимир
 */
public class Task9 {

    public static void main(String[] args) {
        // Дозволені значення
        String test1 = "The user with the nickname koala757677 this month wrote 3 times more comments than the user with the nickname croco181dile920 4 months ago";
        String test2 = "Java 17 and Python3 are popular in 2026";
        String test3 = "Only words without any numbers here";

        printResult(test1);
        printResult(test2);
        printResult(test3);

        // Заборонені значення
        printResult("");
        printResult("    ");
        printResult(null);
    }

    // Допоміжний метод для тестування в main (уся робота з консоллю тільки тут)
    private static void printResult(String sentence) {
        try {
            int count = countAlphanumericWords(sentence);
            System.out.println("Речення: \"" + sentence + "\" -> Комбінацій: " + count);
        } catch (IllegalArgumentException | NullPointerException e) {
            System.out.println("Помилка для рядка [" + sentence + "]: " + e.getMessage());
        }
    }

    public static int countAlphanumericWords(String sentence) {
        if (sentence == null) {
            throw new NullPointerException("Рядок не може бути null");
        }

        if (sentence.trim().isEmpty()) {
            throw new IllegalArgumentException("Рядок не може бути порожнім");
        }

        String[] words = sentence.split("\\s+");
        int count = 0;

        for (String word : words) {
            if (isCombination(word)) {
                count++;
            }
        }

        return count;
    }

    private static boolean isCombination(String word) {
        boolean hasLetter = false;
        boolean hasDigit = false;

        String lowerWord = word.toLowerCase();

        for (char c : lowerWord.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                hasLetter = true;
            } else if (c >= '0' && c <= '9') {
                hasDigit = true;
            } else {
                return false;
            }
        }

        return hasLetter && hasDigit;
    }
}
