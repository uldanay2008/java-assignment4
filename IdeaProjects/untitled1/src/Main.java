public class Main {
  public static void main(String[] args){
    Student student = new Student("Ali", 19, 101, "Computer Science");
    Professor professor = new Professor("Dr. Smith", 45, 501, "Mathematics");
    Staff staff = new Staff("John", 35, 301, "Administrator");

    System.out.println("===Student Infon===");
    student.displayInfo();

    System.out.println("\n===Professor===");
    professor.displayInfo();

    System.out.println("\n===Staff Info===");
    staff.displayInfo();
  }
}