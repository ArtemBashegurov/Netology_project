package lesson_1_3;
import java.util.Scanner;

public class NumberOfDaysInYear {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int count = 0;

        while (true) {
            System.out.print("Введите год: ");
            int year = scanner.nextInt();
            System.out.print("Введите день: ");
            int days = scanner.nextInt();

            int answer = determiningOfDaysInYear(year);

            if (days == answer) {
                count++;
            } else {
                System.out.printf("Неправильно! В этом году %d дней!", answer);
                System.out.println();
                System.out.printf("Набрано очков: %d", count);
                break;
            }
        }
    }

    private static int determiningOfDaysInYear(int year) {
        if (year % 400 == 0) {
            return 366;
        } else if (year % 100 == 0) {
            return 365;
        } else if (year % 4 == 0) {
            return 366;
        } else {
            return 365;
        }
    }
}
