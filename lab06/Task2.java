package lab09;

/**
 * Лабораторна робота №9 (Тема: String)
 * Варіант 8. Завдання №1 (№2 за таблицею).
 * Виконав: студент групи ЦК-41 Курбатов Володимир
 */
public class Task2 {

    public static void main(String[] args) {
        // Дозволені значення
        printResult(21);
        printResult(0);
        printResult(8);
        printResult(255);

        // Заборонені значення
        printResult(-1);
        printResult(-50);
    }

    // Допоміжний метод для виводу результатів та перехоплення помилок у main
    private static void printResult(int number) {
        try {
            String binary = intToBinaryString(number);
            System.out.println("Число " + number + " у двійковій системі: " + binary);
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка для числа " + number + ": " + e.getMessage());
        }
    }

    public static String intToBinaryString(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("Число не може бути від'ємним");
        }

        if (i == 0) {
            return "0";
        }

        String binary = "";
        int number = i;

        while (number > 0) {
            int remainder = number % 2;
            binary = remainder + binary;
            number = number / 2;
        }

        return binary;
    }
}
