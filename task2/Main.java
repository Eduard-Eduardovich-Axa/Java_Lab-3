import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        // Создаем студентов через конструктор с параметрами
        Student s1 = new Student("Иван Иванов", 1001);
        Student s2 = new Student("Мария Петрова", 1002);
        
        // Создаем студента через конструктор по умолчанию
        Student s3 = new Student();
        s3.name = "Алексей Сидоров";
        s3.studentId = 1003;
        
        // Пишем в файл
        FileWriter writer = new FileWriter("constructors.txt");
        writer.write("Через конструктор с параметрами:\n");
        writer.write(s1.name + " " + s1.studentId + "\n");
        writer.write(s2.name + " " + s2.studentId + "\n\n");
        
        writer.write("Через конструктор по умолчанию:\n");
        writer.write(s3.name + " " + s3.studentId + "\n");
        writer.close();
        
        System.out.println("Файл constructors.txt создан");
    }
}