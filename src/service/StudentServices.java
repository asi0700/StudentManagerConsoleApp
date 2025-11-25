package service;

import model.Student;

import java.util.ArrayList;
import java.util.List;

public class StudentServices {
    List<Student> students = new ArrayList<>();
    String DATA_File = "students.txt";

    public StudentServices() {
        loadStudentsFromFile();
    }

    public  boolean addStudents(Student student){
        if (student == null || student.getName() == null || student.getName().trim().isEmpty()) {
            System.err.println("Ошибка: имя студента не может быть пустым");
            return false;
        }

        if (student.getAge() < 16 || student.getAge() > 30) {
            System.err.println("Ошибка: возраст студента должен быть от 16 до 30 лет!");
            return  false;
        }

        students.add(student);
        saveStudentsToFile();
        System.out.println("Студент успешно добавлен: " + student.getName());
        return true;
    }

    public List<Student> getAllStudents() {
        if (students == null || students.isEmpty()) {
            System.out.println("Пока нет студентов в списке");
            return new ArrayList<>();
        }
        for (Student student : students) {
            System.out.println(student);
        }
        return students;
    }



    private void loadStudentsFromFile() {

    }

    private void saveStudentsToFile() {

    }

}
