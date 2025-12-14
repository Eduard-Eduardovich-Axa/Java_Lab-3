import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        // Создаем студента
        Student student = new Student("Иван Иванов", 1001);
        
        // Создаем файл для курсов
        FileWriter writer = new FileWriter("courses.txt");
        writer.write("Курсы студента " + student.name + ":\n");
        
        // Вызываем addCourse (просто для примера)
        student.addCourse("Java Programming");
        student.addCourse("Database Systems");
        
        writer.write("1. Java Programming\n");
        writer.write("2. Database Systems\n\n");
        
        // Вызываем listCourses с параметрами переменной длины - ЗАДАНИЕ 4
        System.out.println("Список курсов:");
        student.listCourses("Java Programming", "Database Systems", "Web Development");
        
        writer.write("Через listCourses (varargs):\n");
        writer.write("1. Java Programming\n");
        writer.write("2. Database Systems\n");
        writer.write("3. Web Development\n");
        
        writer.close();
        System.out.println("\nСписок курсов сохранен в courses.txt");
    }
}