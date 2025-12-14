import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        // Создаем студента
        Student student = new Student("Иван Иванов", 1001);
        
        // Создаем файл для лога
        FileWriter writer = new FileWriter("update_log.txt");
        
        // Вызываем printInfo (будет выведено в консоль)
        writer.write("До изменения:\n");
        writer.write(student.name + " " + student.studentId + "\n\n");
        
        System.out.println("До изменения:");
        student.printInfo();
        
        // Меняем имя
        student.updateName("Иван Петров");
        
        // Вызываем printInfo снова
        writer.write("После изменения:\n");
        writer.write(student.name + " " + student.studentId + "\n");
        
        System.out.println("\nПосле изменения:");
        student.printInfo();
        
        writer.close();
        System.out.println("\nЛог сохранен в update_log.txt");
    }
}