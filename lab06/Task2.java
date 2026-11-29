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


}
