import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        // Создаем двух студентов
        Student s1 = new Student();
        s1.name = "Иван Иванов";
        s1.studentId = 1001;
        
        Student s2 = new Student();
        s2.name = "Мария Петрова";
        s2.studentId = 1002;
        
        // Пишем в файл
        FileWriter writer = new FileWriter("students.txt");
        writer.write(s1.name + " " + s1.studentId + "\n");
        writer.write(s2.name + " " + s2.studentId + "\n");
        writer.close();
        
        System.out.println("Файл students.txt создан");
    }
}