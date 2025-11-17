package task4;

import java.util.Date;
import java.util.Calendar;
import java.util.Scanner;

public class Task4 {

    public static void createDateAndCalendar() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Задание 4 ===");

        // Ввод даты
        System.out.print("Введите год: ");
        int year = scanner.nextInt();
        System.out.print("Введите месяц (1-12): ");
        int month = scanner.nextInt();
        System.out.print("Введите число: ");
        int day = scanner.nextInt();

        // Ввод времени
        System.out.print("Введите часы: ");
        int hours = scanner.nextInt();
        System.out.print("Введите минуты: ");
        int minutes = scanner.nextInt();

        // Создание объекта Date (устаревший способ, но по заданию)
        @SuppressWarnings("deprecation")
        Date date = new Date(year - 1900, month - 1, day, hours, minutes);

        // Создание объекта Calendar
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.YEAR, year);
        calendar.set(Calendar.MONTH, month - 1);
        calendar.set(Calendar.DAY_OF_MONTH, day);
        calendar.set(Calendar.HOUR_OF_DAY, hours);
        calendar.set(Calendar.MINUTE, minutes);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);

        System.out.println("Созданный объект Date: " + date);
        System.out.println("Созданный объект Calendar: " + calendar.getTime());
        System.out.println("Calendar в деталях: ");
        System.out.println("  Год: " + calendar.get(Calendar.YEAR));
        System.out.println("  Месяц: " + (calendar.get(Calendar.MONTH) + 1));
        System.out.println("  День: " + calendar.get(Calendar.DAY_OF_MONTH));
        System.out.println("  Часы: " + calendar.get(Calendar.HOUR_OF_DAY));
        System.out.println("  Минуты: " + calendar.get(Calendar.MINUTE));
        System.out.println();
    }

    public static void main(String[] args) {
        createDateAndCalendar();
    }
}
