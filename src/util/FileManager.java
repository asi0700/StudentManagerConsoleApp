package util;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    //чтение из файла
    public static List<String>  readStudentFiles(String fileName) {
        List<String> lines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))){
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
        }
        return lines;
    }

    //запись в файл
    public static void savedStudentToFile(String fileName, List<String>studentData) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))){
            for (String data : studentData) {
                writer.write(data);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Ошибка записи в файл: " + e.getMessage());
        }
    }

    //проверка существования файла
    public static boolean fileExists(String fileName) {
        return  new File(fileName).exists();
    }
}
