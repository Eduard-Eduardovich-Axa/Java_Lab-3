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
    
    // Метод для вывода информации
    public void printInfo() {
        System.out.println(name + " " + studentId);
    }
    
    // Метод для изменения имени
    public void updateName(String newName) {
        this.name = newName;
    }
    
    // Метод для добавления курса (просто для примера)
    public void addCourse(String course) {
        // В реальности тут была бы логика добавления курса
        System.out.println("Курс добавлен: " + course);
    }
    
    // Метод с параметрами переменной длины (varargs) - ЗАДАНИЕ 4
    public void listCourses(String... courses) {
        for (String course : courses) {
            System.out.println("- " + course);
        }
    }
}