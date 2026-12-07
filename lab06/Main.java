
package lab06;

public class Main {

    public static void main(String[] args) {

        int number = 21;
        System.out.println("Число у двійковій системі: "
                + Task2.intToBinaryString(number));

        String sentence = "The user koala757677 wrote 3 comments "
                + "and croco181dile920 wrote 4";

        System.out.println("Кількість комбінацій: "
                + Task9.countAlphanumericWords(sentence));
    }
}
