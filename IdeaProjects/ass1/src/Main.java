public class Event{
    private String name;
    private String time;
    private String date;


}
public class Student {

    private String name;
    private int age;
    private double gpa;

    // Конструктор
    public Student(String name, int age, double gpa) {
        this.name = name;
        this.age = age;
        this.gpa = gpa;
    }

    // Getters и Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    // Метод
    public void displayInfo() {
        System.out.println("Student: " + name +
                ", Age: " + age +
                ", GPA: " + gpa);
    }
}
