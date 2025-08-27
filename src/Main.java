import java.util.*;

public class Main{

static class Student{
    private int studentId;
    private String name;
    private double marks;

    public Student(int studentId, String name, double marks){
        this.studentId = studentId;
        this.name = name;
        this.marks = marks;
    }
    public String toString(){
        return "ID: " + studentId + ", Name: " + name + ", Marks: " + marks;
    }

    public int getStudentId(){
        return studentId;
    }

    public String getName(){
        return name;
    }

    public double getMarks(){
        return marks;
    }
}

    public static void main(String[] args){
        ArrayList<Student> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
//        System.out.println("Hello");
        Student s1 = new Student(12, "Nishant", 80);
        students.add(s1);
//        System.out.println(s1);
        System.out.println("Select Option from 1 - 4");
        System.out.println("1: Add Student");
        System.out.println("2: Display All Students");
        System.out.println("3: Find Student by Id");
        System.out.println("4: Exit");

        while(true){
            System.out.println("Select an option");
            System.out.println();
            int option = sc.nextInt();
            switch(option){
                case 1:
                    System.out.println("Enter Student Id, Name and Marks");
                    int sid = sc.nextInt();
                    sc.nextLine(); // Consume newline
                    String name = sc.nextLine(); // Now can handle full names
                    double marks = sc.nextDouble();

                    boolean exists = false;
                    for (Student student : students) {
                        if(student.getStudentId() == sid) {
                            exists = true;
                            break;
                        }
                    }

                    if (exists) {
                        System.out.println("Student with this ID already exists!");
                    } else {
                        students.add(new Student(sid, name, marks));
                        System.out.println("Student added successfully!");
                    }
                    break;

                case 2:
                    for (Student student : students) {
                        System.out.println(student);
                    }
                    break;

                case 3:
                    System.out.println("Enter the Id you want to search");
                    int sids = sc.nextInt();
                    boolean found = false;
                    for (Student student: students){
                        if(student.getStudentId() == sids){
                            System.out.println(student);
                            found = true;
                            break; // Found it, no need to continue
                        }
                    }
                    if (!found) {
                        System.out.println("Student not found!");
                    }
                    break;

                case 4:
                    System.exit(0);

            }
        }
    }
}
