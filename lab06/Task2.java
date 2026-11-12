package lab06;

/**
 * Лабораторна робота №6 (Тема: String)
 * Варіант 8. Завдання №1 (№2 за таблицею завдань).
 * Студент: Курбатов Володимир (група ЦК-41)
 *
 * Умова:
 * String intToBinaryString(int i) {}
 * Перетворити значення int у об’єкт String, що представляє собою
 * число у двійковій системі числення.
 * Приклад: аргумент 21 -> результат "10101"
 */
public class Task2 {

    /**
     * Перетворює число int у двійковий рядок.
     *
     * @param i невід'ємне число для перетворення
     * @return рядок із двійковим представленням числа
     * @throws IllegalArgumentException якщо аргумент i < 0
     */
    public static String intToBinaryString(int i) {
        // Перевірка аргументу: за умовою число має бути коректним (невід'ємним)
        if (i < 0) {
            throw new IllegalArgumentException("Число не може бути від'ємним: " + i);
        }

        // Окремий випадок для 0
        if (i == 0) {
            return "0";
        }

        String binary = "";
        int number = i;

        // Ділимо число на 2 і записуємо залишки з кінця на початок
        while (number > 0) {
            int remainder = number % 2;
            binary = remainder + binary; // дописуємо новий розряд на початок рядка
            number = number / 2;
        }

        return binary;
    }

    public static void main(String[] args) {
        System.out.println("=== Тестування Завдання 1 (Клас Task2) ===");

        // --- Дозволені комбінації аргументів ---
        System.out.println("\n--- Дозволені значення ---");

        int test1 = 21; // приклад з умови лабораторної роботи
        System.out.println("Число: " + test1 + " -> Двійковий вигляд: " + intToBinaryString(test1));

        int test2 = 0;
        System.out.println("Число: " + test2 + " -> Двійковий вигляд: " + intToBinaryString(test2));

        int test3 = 10;
        System.out.println("Число: " + test3 + " -> Двійковий вигляд: " + intToBinaryString(test3));

        int test4 = 511;
        System.out.println("Число: " + test4 + " -> Двійковий вигляд: " + intToBinaryString(test4));

        // --- Заборонені комбінації аргументів ---
        System.out.println("\n--- Заборонені значення (перевірка виключень) ---");

        try {
            int invalidNumber = -5;
            System.out.println("Спроба перетворити число: " + invalidNumber);
            intToBinaryString(invalidNumber);
        } catch (IllegalArgumentException e) {
            System.out.println("Перехоплено очікуване виключення: " + e.getMessage());
        }

        try {
            int invalidNumber = -100;
            System.out.println("Спроба перетворити число: " + invalidNumber);
            intToBinaryString(invalidNumber);
        } catch (IllegalArgumentException e) {
            System.out.println("Перехоплено очікуване виключення: " + e.getMessage());
        }
    }
}
