package task1;

import java.util.Date;
import java.text.SimpleDateFormat;

public class Task1 {
    private String developerName;
    private Date assignmentReceived;
    private Date assignmentCompleted;

    public Task1(String developerName) {
        this.developerName = developerName;
        this.assignmentReceived = new Date(); // Текущее время получения задания
    }

    public void completeAssignment() {
        this.assignmentCompleted = new Date(); // Текущее время сдачи задания
    }

    public void printAssignmentInfo() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd.MM.yyyy HH:mm:ss");

        System.out.println("=== Задание 1 ===");
        System.out.println("Фамилия разработчика: " + developerName);
        System.out.println("Дата и время получения задания: " + dateFormat.format(assignmentReceived));

        if (assignmentCompleted != null) {
            System.out.println("Дата и время сдачи задания: " + dateFormat.format(assignmentCompleted));
        } else {
            System.out.println("Задание еще не сдано");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Task1 task = new Task1("Иванов");
        task.printAssignmentInfo();

        // Имитация завершения задания
        try {
            Thread.sleep(2000); // Задержка 2 секунды
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        task.completeAssignment();
        task.printAssignmentInfo();
    }
}