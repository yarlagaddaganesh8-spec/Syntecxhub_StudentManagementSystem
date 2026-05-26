import java.util.ArrayList;
import java.util.Scanner;

class Student {

    private String id;
    private String name;

    private int subject1;
    private int subject2;
    private int subject3;

    private int total;
    private double percentage;
    private String grade;

    // Constructor
    public Student(String id, String name,
                   int subject1, int subject2, int subject3) {

        this.id = id;
        this.name = name;

        this.subject1 = subject1;
        this.subject2 = subject2;
        this.subject3 = subject3;

        calculateResult();
    }

    // Calculate Total, Percentage, Grade
    public void calculateResult() {

        total = subject1 + subject2 + subject3;

        percentage = total / 3.0;

        if (percentage >= 90)
            grade = "A+";
        else if (percentage >= 75)
            grade = "A";
        else if (percentage >= 60)
            grade = "B";
        else if (percentage >= 50)
            grade = "C";
        else
            grade = "Fail";
    }

    // Getter Methods
    public String getId() {
        return id;
    }

    // Update Student Details
    public void updateStudent(String name,
                              int subject1,
                              int subject2,
                              int subject3) {

        this.name = name;
        this.subject1 = subject1;
        this.subject2 = subject2;
        this.subject3 = subject3;

        calculateResult();
    }

    // Display Student Details
    public void displayStudent() {

        System.out.println("\n================================");
        System.out.println("Student ID      : " + id);
        System.out.println("Student Name    : " + name);

        System.out.println("Subject 1 Marks : " + subject1);
        System.out.println("Subject 2 Marks : " + subject2);
        System.out.println("Subject 3 Marks : " + subject3);

        System.out.println("Total Marks     : " + total);
        System.out.println("Percentage      : " + percentage + "%");
        System.out.println("Grade           : " + grade);
        System.out.println("================================");
    }
}

public class StudentManagementSystem {

    static ArrayList<Student> students = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    // Validate Marks
    public static boolean isValidMarks(int marks) {

        return marks >= 0 && marks <= 100;
    }

    // Add Student
    public static void addStudent() {

        System.out.print("Enter Student ID: ");
        String id = sc.next();

        // Duplicate Check
        for (Student s : students) {

            if (s.getId().equalsIgnoreCase(id)) {

                System.out.println("Student ID already exists!");
                return;
            }
        }

        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Subject 1 Marks: ");
        int s1 = sc.nextInt();

        System.out.print("Enter Subject 2 Marks: ");
        int s2 = sc.nextInt();

        System.out.print("Enter Subject 3 Marks: ");
        int s3 = sc.nextInt();

        // Validation
        if (!isValidMarks(s1) ||
            !isValidMarks(s2) ||
            !isValidMarks(s3)) {

            System.out.println("Invalid Marks! Enter marks between 0 to 100.");
            return;
        }

        students.add(new Student(id, name, s1, s2, s3));

        System.out.println("Student Added Successfully!");
    }

    // View Students
    public static void viewStudents() {

        if (students.isEmpty()) {

            System.out.println("No Student Records Found!");
            return;
        }

        System.out.println("\n========= STUDENT RECORDS =========");

        for (Student s : students) {

            s.displayStudent();
        }
    }

    // Search Student
    public static void searchStudent() {

        System.out.print("Enter Student ID to Search: ");

        String id = sc.next();

        for (Student s : students) {

            if (s.getId().equalsIgnoreCase(id)) {

                System.out.println("Student Found!");
                s.displayStudent();
                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    // Update Student
    public static void updateStudent() {

        System.out.print("Enter Student ID to Update: ");

        String id = sc.next();

        for (Student s : students) {

            if (s.getId().equalsIgnoreCase(id)) {

                sc.nextLine();

                System.out.print("Enter New Name: ");
                String name = sc.nextLine();

                System.out.print("Enter New Subject 1 Marks: ");
                int s1 = sc.nextInt();

                System.out.print("Enter New Subject 2 Marks: ");
                int s2 = sc.nextInt();

                System.out.print("Enter New Subject 3 Marks: ");
                int s3 = sc.nextInt();

                // Validation
                if (!isValidMarks(s1) ||
                    !isValidMarks(s2) ||
                    !isValidMarks(s3)) {

                    System.out.println("Invalid Marks!");
                    return;
                }

                s.updateStudent(name, s1, s2, s3);

                System.out.println("Student Updated Successfully!");
                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    // Delete Student
    public static void deleteStudent() {

        System.out.print("Enter Student ID to Delete: ");

        String id = sc.next();

        for (Student s : students) {

            if (s.getId().equalsIgnoreCase(id)) {

                students.remove(s);

                System.out.println("Student Deleted Successfully!");
                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    // Main Method
    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println("     STUDENT MANAGEMENT SYSTEM");
            System.out.println("======================================");

            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.println("======================================");

            System.out.print("Enter Your Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    System.out.println("Thank You For Using The System!");
                    break;

                default:
                    System.out.println("Invalid Choice! Please Try Again.");
            }

        } while (choice != 6);

        sc.close();
    }
}