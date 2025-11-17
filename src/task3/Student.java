package task3;

import java.util.Date;
import java.text.SimpleDateFormat;

public class Student {
    private String name;
    private int age;
    private Date birthDate;

    public Student(String name, int age, Date birthDate) {
        this.name = name;
        this.age = age;
        this.birthDate = birthDate;
    }

    // Метод для форматированного вывода даты рождения
    public String getFormattedBirthDate(String formatType) {
        SimpleDateFormat dateFormat;

        switch (formatType.toLowerCase()) {
            case "short":
                dateFormat = new SimpleDateFormat("dd.MM.yy");
                break;
            case "medium":
                dateFormat = new SimpleDateFormat("dd MMM yyyy");
                break;
            case "full":
                dateFormat = new SimpleDateFormat("dd MMMM yyyy 'г.'");
                break;
            default:
                dateFormat = new SimpleDateFormat("dd.MM.yyyy");
        }

        return dateFormat.format(birthDate);
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", birthDate=" + getFormattedBirthDate("medium") +
                '}';
    }

    // Перегруженный toString с возможностью выбора формата
    public String toString(String dateFormat) {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", birthDate=" + getFormattedBirthDate(dateFormat) +
                '}';
    }

    // Геттеры и сеттеры
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public Date getBirthDate() { return birthDate; }
    public void setBirthDate(Date birthDate) { this.birthDate = birthDate; }

    public static void main(String[] args) {
        System.out.println("=== Задание 3 ===");
        Student student = new Student("Петр Иванов", 20, new Date(100, 0, 15)); // 15.01.2000

        System.out.println("Короткий формат: " + student.getFormattedBirthDate("short"));
        System.out.println("Средний формат: " + student.getFormattedBirthDate("medium"));
        System.out.println("Полный формат: " + student.getFormattedBirthDate("full"));

        System.out.println("toString(): " + student.toString());
        System.out.println("toString('full'): " + student.toString("full"));
        System.out.println();
    }
}