public class Student {
    String name;
    int studentId;
    
    // Конструктор по умолчанию
    public Student() {
    }
    
    // Конструктор с параметрами
    public Student(String name, int studentId) {
        this.name = name;
        this.studentId = studentId;
    }
    
    // Метод для вывода информации (задание 3)
    public void printInfo() {
        System.out.println(name + " " + studentId);
    }
    
    // Метод для изменения имени (задание 3)
    public void updateName(String newName) {
        this.name = newName;
    }
}