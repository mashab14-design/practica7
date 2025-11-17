package task5;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

public class Task5 {

    private static final int OPERATION_COUNT = 100000;

    public static void comparePerformance() {
        System.out.println("=== Задание 5 ===");
        System.out.println("Сравнение ArrayList и LinkedList");
        System.out.println("Количество операций: " + OPERATION_COUNT);
        System.out.println();

        // Тестирование добавления в конец
        testAddToEnd();

        // Тестирование добавления в начало
        testAddToBeginning();

        // Тестирование добавления в середину
        testAddToMiddle();

        // Тестирование удаления из начала
        testRemoveFromBeginning();

        // Тестирование удаления из конца
        testRemoveFromEnd();

        // Тестирование удаления из середины
        testRemoveFromMiddle();

        // Тестирование поиска
        testSearch();
    }

    private static void testAddToEnd() {
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

        long startTime = System.nanoTime();
        for (int i = 0; i < OPERATION_COUNT; i++) {
            arrayList.add(i);
        }
        long arrayListTime = System.nanoTime() - startTime;

        startTime = System.nanoTime();
        for (int i = 0; i < OPERATION_COUNT; i++) {
            linkedList.add(i);
        }
        long linkedListTime = System.nanoTime() - startTime;

        System.out.println("Добавление в конец:");
        System.out.printf("ArrayList:  %10d нс\n", arrayListTime);
        System.out.printf("LinkedList: %10d нс\n", linkedListTime);
        printWinner(arrayListTime, linkedListTime);
    }

    private static void testAddToBeginning() {
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

        long startTime = System.nanoTime();
        for (int i = 0; i < OPERATION_COUNT; i++) {
            arrayList.add(0, i);
        }
        long arrayListTime = System.nanoTime() - startTime;

        startTime = System.nanoTime();
        for (int i = 0; i < OPERATION_COUNT; i++) {
            linkedList.add(0, i);
        }
        long linkedListTime = System.nanoTime() - startTime;

        System.out.println("Добавление в начало:");
        System.out.printf("ArrayList:  %10d нс\n", arrayListTime);
        System.out.printf("LinkedList: %10d нс\n", linkedListTime);
        printWinner(arrayListTime, linkedListTime);
    }

    private static void testAddToMiddle() {
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

        // Предварительное заполнение
        for (int i = 0; i < OPERATION_COUNT; i++) {
            arrayList.add(i);
            linkedList.add(i);
        }

        long startTime = System.nanoTime();
        for (int i = 0; i < OPERATION_COUNT / 10; i++) {
            arrayList.add(arrayList.size() / 2, i);
        }
        long arrayListTime = System.nanoTime() - startTime;

        startTime = System.nanoTime();
        for (int i = 0; i < OPERATION_COUNT / 10; i++) {
            linkedList.add(linkedList.size() / 2, i);
        }
        long linkedListTime = System.nanoTime() - startTime;

        System.out.println("Добавление в середину:");
        System.out.printf("ArrayList:  %10d нс\n", arrayListTime);
        System.out.printf("LinkedList: %10d нс\n", linkedListTime);
        printWinner(arrayListTime, linkedListTime);
    }

    private static void testRemoveFromBeginning() {
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

        // Предварительное заполнение
        for (int i = 0; i < OPERATION_COUNT; i++) {
            arrayList.add(i);
            linkedList.add(i);
        }

        long startTime = System.nanoTime();
        while (!arrayList.isEmpty()) {
            arrayList.remove(0);
        }
        long arrayListTime = System.nanoTime() - startTime;

        startTime = System.nanoTime();
        while (!linkedList.isEmpty()) {
            linkedList.remove(0);
        }
        long linkedListTime = System.nanoTime() - startTime;

        System.out.println("Удаление из начала:");
        System.out.printf("ArrayList:  %10d нс\n", arrayListTime);
        System.out.printf("LinkedList: %10d нс\n", linkedListTime);
        printWinner(arrayListTime, linkedListTime);
    }

    private static void testRemoveFromEnd() {
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

        // Предварительное заполнение
        for (int i = 0; i < OPERATION_COUNT; i++) {
            arrayList.add(i);
            linkedList.add(i);
        }

        long startTime = System.nanoTime();
        while (!arrayList.isEmpty()) {
            arrayList.remove(arrayList.size() - 1);
        }
        long arrayListTime = System.nanoTime() - startTime;

        startTime = System.nanoTime();
        while (!linkedList.isEmpty()) {
            linkedList.remove(linkedList.size() - 1);
        }
        long linkedListTime = System.nanoTime() - startTime;

        System.out.println("Удаление из конца:");
        System.out.printf("ArrayList:  %10d нс\n", arrayListTime);
        System.out.printf("LinkedList: %10d нс\n", linkedListTime);
        printWinner(arrayListTime, linkedListTime);
    }

    private static void testRemoveFromMiddle() {
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

        // Предварительное заполнение
        for (int i = 0; i < OPERATION_COUNT; i++) {
            arrayList.add(i);
            linkedList.add(i);
        }

        long startTime = System.nanoTime();
        while (arrayList.size() > OPERATION_COUNT / 10) {
            arrayList.remove(arrayList.size() / 2);
        }
        long arrayListTime = System.nanoTime() - startTime;

        startTime = System.nanoTime();
        while (linkedList.size() > OPERATION_COUNT / 10) {
            linkedList.remove(linkedList.size() / 2);
        }
        long linkedListTime = System.nanoTime() - startTime;

        System.out.println("Удаление из середины:");
        System.out.printf("ArrayList:  %10d нс\n", arrayListTime);
        System.out.printf("LinkedList: %10d нс\n", linkedListTime);
        printWinner(arrayListTime, linkedListTime);
    }

    private static void testSearch() {
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();
        Random random = new Random();

        // Предварительное заполнение
        for (int i = 0; i < OPERATION_COUNT; i++) {
            arrayList.add(i);
            linkedList.add(i);
        }

        long startTime = System.nanoTime();
        for (int i = 0; i < OPERATION_COUNT / 10; i++) {
            int index = arrayList.indexOf(random.nextInt(OPERATION_COUNT));
        }
        long arrayListTime = System.nanoTime() - startTime;

        startTime = System.nanoTime();
        for (int i = 0; i < OPERATION_COUNT / 10; i++) {
            int index = linkedList.indexOf(random.nextInt(OPERATION_COUNT));
        }
        long linkedListTime = System.nanoTime() - startTime;

        System.out.println("Поиск элемента:");
        System.out.printf("ArrayList:  %10d нс\n", arrayListTime);
        System.out.printf("LinkedList: %10d нс\n", linkedListTime);
        printWinner(arrayListTime, linkedListTime);
    }

    private static void printWinner(long time1, long time2) {
        if (time1 < time2) {
            System.out.println("Победитель: ArrayList (быстрее на " + (time2 - time1) + " нс)");
        } else if (time1 > time2) {
            System.out.println("Победитель: LinkedList (быстрее на " + (time1 - time2) + " нс)");
        } else {
            System.out.println("Время выполнения одинаково");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        comparePerformance();
    }
}
