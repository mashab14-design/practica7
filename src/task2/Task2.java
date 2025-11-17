package task2;

import java.util.Date;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.Scanner;

public class Task2 {

    public static void compareDates() {
        Scanner scanner = new Scanner(System.in);
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd.MM.yyyy");

        System.out.println("=== Задание 2 ===");
        System.out.print("Введите дату в формате ДД.ММ.ГГГГ: ");
        String userInput = scanner.nextLine();

        try {
            Date userDate = dateFormat.parse(userInput);
            Date currentDate = new Date();

            System.out.println("Введенная дата: " + dateFormat.format(userDate));
            System.out.println("Текущая дата: " + dateFormat.format(currentDate));

            if (userDate.before(currentDate)) {
                System.out.println("Введенная дата РАНЬШЕ текущей даты");
            } else if (userDate.after(currentDate)) {
                System.out.println("Введенная дата ПОЗЖЕ текущей даты");
            } else {
                System.out.println("Даты РАВНЫ");
            }

        } catch (ParseException e) {
            System.out.println("Ошибка: неверный формат даты!");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        compareDates();
    }
}