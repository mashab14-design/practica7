//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import task1.Task1;
import task2.Task2;
import task3.Student;
import task4.Task4;
import task5.Task5;

public class Main {
    public static void main(String[] args) {
        // Задание 1
        Task1 task1 = new Task1("Бацева");
        task1.completeAssignment();
        task1.printAssignmentInfo();

        // Задание 2
        Task2.compareDates();
        // Задание 3
        Student student = new Student("Бацева Мария", 20, new java.util.Date(100, 0, 15));
        System.out.println("=== Задание 3 ===");
        System.out.println(student.toString());
        System.out.println(student.toString("full"));
        System.out.println();

        // Задание 4
        Task4.createDateAndCalendar();

        // Задание 5
        Task5.comparePerformance();
    }
}