package service;

import model.Student;
import util.FileManager;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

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

    public List<Student> nameSearch(String searchName) {
        return students.stream()
                .filter(student -> student.getName().toLowerCase().contains(searchName.toLowerCase()))
                .collect(Collectors.toList());
    }

    public boolean removeStudentById(Long id) {
        if (id == null || id <= 0) {
            System.err.println("ID должен быть положительным числом!");
            return false;
        }

        int initialSize = students.size();
        students.removeIf(student ->  student.getId().equals(id));

        boolean removed = students.size() < initialSize;
        if (removed) {
            saveStudentsToFile();
            System.out.println("Студент с ID '" + id + "' удален");
        }else {
            System.out.println("Студент с ID '" + id + "' не найден");
        }
        return removed;
    }

    public void sortByAge() {
        students.sort(Comparator.comparingInt(Student::getAge));
    }


    private void loadStudentsFromFile() {
        if (FileManager.fileExists(DATA_File)) {
            List<String> lines = FileManager.readStudentFiles(DATA_File);
            for (String line : lines){
                Student student = parseStudentFromString(line);
                if (student != null) {
                    students.add(student);
                }
            }
        }
    }

    private void saveStudentsToFile() {
        List<String> studentData = new ArrayList<>();
        for (Student student : students) {
            studentData.add(convertStudentToString(student));
        }
        FileManager.savedStudentToFile(DATA_File, studentData);
    }

    private Student parseStudentFromString(String data) {
        try {
            String[] parts = data.split(",");
            return  new Student(
                    Long.parseLong(parts[0]),
                    parts[1],
                    Integer.parseInt(parts[2]),
                    Integer.parseInt(parts[3]));
        }catch (Exception e) {
            return null;
        }
    }

    public String  convertStudentToString(Student student){
        return student.getId() + "," + student.getName() + "," + student.getAge() + "," + student.getGroupId();
    }

}
