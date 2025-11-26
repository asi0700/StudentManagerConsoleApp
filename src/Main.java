import model.Student;
import service.StudentServices;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentServices studentServices = new StudentServices();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Система управления студентами ===");

        while (true) {
            System.out.println("\n1. Добавить студента");
            System.out.println("2. Показать всех студентов");
            System.out.println("3. Найти студента по ID");
            System.out.println("4. Отсортировать по возрасту");
            System.out.println("5. Удалить студента");
            System.out.println("6. Выход");
            System.out.print("Выберите действие: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addStudentMain(studentServices, scanner);
                    break;
                case 2:
                    showAllStudents(studentServices);
                    break;
                case 3:
                    findStudentByName(studentServices, scanner);
                    break;
                case 4:
                    sortAge(studentServices);
                    break;
                case 5:
                    removeStudentById(studentServices, scanner);
                    break;
                case 6:
                    System.out.println("Выход из программы...");
                    return;
                default:
                    System.out.println("Неверный выбор");
            }
        }

    }

    private static void addStudentMain(StudentServices service, Scanner scanner) {
        System.out.println("Введите ID: ");
        Long id = scanner.nextLong();
        scanner.nextLine();

        System.out.println("Введите имя: ");
        String name = scanner.nextLine();

        System.out.println("Введите возраст: ");
        int age = scanner.nextInt();

        System.out.println("Введите ID группы: ");
        int  groupId = scanner.nextInt();

        Student student = new Student(id,name, age, groupId);
        service.addStudents(student);
    }

    private static void showAllStudents(StudentServices service) {
        List<Student> students = service.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("Студентов нет в системе");
        } else {
            System.out.println("\nСписок всех студентов:");
            for (Student student : students) {
                System.out.println(student);
            }
        }
    }

    private static  void findStudentByName(StudentServices service, Scanner scanner) {
        System.out.println("Введите имя студента для поиска: ");
        String name = scanner.nextLine();

        List<Student> foundstudent = service.nameSearch(name);

        if (foundstudent != null) {
            System.out.println("Найден студент: " + foundstudent);
        } else {
            System.out.println("Студент с именем '" + name + "' не найден");
        }
    }

    private static  void sortAge(StudentServices service) {
        if (service.getAllStudents().isEmpty()) {
            System.out.println("Список студентов пуст");
            return;
        }

        service.sortByAge();

        System.out.println("Студенты отсортированы по возрасту:");
        service.getAllStudents().forEach(System.out::println);
    }

    private static void removeStudentById(StudentServices service, Scanner scanner) {
        System.out.println("Введите ID студента для удаления: ");
        String  input = scanner.nextLine().trim();

        try {
            Long id = Long.parseLong(input);

            service.removeStudentById(id);
        } catch (NumberFormatException e) {
            System.err.println("Ошибка: Введите корректный числовой ID!");
        } catch (Exception e) {
            System.out.println("Произошла ошибка при удалении: " + e.getMessage());
        }
    }

}