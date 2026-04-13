import java.util.*;

// Base Class
class Person {
    String name;
    int id;

    Person(String name, int id) {
        this.name = name;
        this.id = id;
    }

    void displayDetails() {
        System.out.println("Name: " + name + ", ID: " + id);
    }
}

// Student Class
class Student extends Person {
    String course;
    int marks;

    Student(String name, int id, String course, int marks) {
        super(name, id);
        this.course = course;
        this.marks = marks;
    }

    @Override
    void displayDetails() {
        System.out.println("Student: " + name + ", ID: " + id +
                ", Course: " + course + ", Marks: " + marks);
    }
}

// Teacher Class
class Teacher extends Person {
    String subject;
    double salary;

    Teacher(String name, int id, String subject, double salary) {
        super(name, id);
        this.subject = subject;
        this.salary = salary;
    }

    @Override
    void displayDetails() {
        System.out.println("Teacher: " + name + ", ID: " + id +
                ", Subject: " + subject + ", Salary: " + salary);
    }
}

// Main Class (IMPORTANT: must be Main for most online compilers)
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Person[] records = new Person[100];
        int count = 0;

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Add Student");
            System.out.println("2. Add Teacher");
            System.out.println("3. Display Records");
            System.out.println("4. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                String name = sc.nextLine();
                int id = sc.nextInt();
                sc.nextLine();
                String course = sc.nextLine();
                int marks = sc.nextInt();
                sc.nextLine();

                records[count++] = new Student(name, id, course, marks);
                System.out.println("Student Added!");

            } else if (choice == 2) {
                String name = sc.nextLine();
                int id = sc.nextInt();
                sc.nextLine();
                String subject = sc.nextLine();
                double salary = sc.nextDouble();
                sc.nextLine();

                records[count++] = new Teacher(name, id, subject, salary);
                System.out.println("Teacher Added!");

            } else if (choice == 3) {
                if (count == 0) {
                    System.out.println("No records found!");
                } else {
                    for (int i = 0; i < count; i++) {
                        records[i].displayDetails();
                    }
                }

            } else if (choice == 4) {
                System.out.println("Exiting...");
                break;

            } else {
                System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}