import java.util.*;
import java.io.*;

public class StudentManagementSystem {

    private static Map<Integer, Student> studentMap = new HashMap<>();
    private static Map<Integer, Course> courseMap = new HashMap<>();
    private static Map<Integer, List<Integer>> enrollmentMap = new HashMap<>();

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            showMenu();

            try {
                int choice = scanner.nextInt();

                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> addCourse();
                    case 3 -> enrollStudent();
                    case 4 -> displayStudents();
                    case 5 -> displayEnrollments();
                    case 6 -> saveToFile();
                    case 7 -> exitSystem();
                    default -> System.out.println("Invalid choice!");
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Try again.");
                scanner.nextLine();
            } catch (InvalidDataException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n==== MENU ====");
        System.out.println("1. Add Student");
        System.out.println("2. Add Course");
        System.out.println("3. Enroll Student");
        System.out.println("4. View Students");
        System.out.println("5. View Enrollments");
        System.out.println("6. Save Data");
        System.out.println("7. Exit");
        System.out.print("Enter choice: ");
    }

    private static void addStudent() throws InvalidDataException {
        System.out.print("Student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        validate(name, email);

        studentMap.put(id, new Student(id, name, email));
        System.out.println("Student added!");
    }

    private static void addCourse() throws InvalidDataException {
        System.out.print("Course ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Course Name: ");
        String name = scanner.nextLine();

        System.out.print("Fee: ");
        double fee = scanner.nextDouble();

        if (name.isEmpty() || fee <= 0) {
            throw new InvalidDataException("Invalid course details!");
        }

        courseMap.put(id, new Course(id, name, fee));
        System.out.println("Course added!");
    }

    private static void enrollStudent() throws InvalidDataException {
        System.out.print("Student ID: ");
        int sid = scanner.nextInt();

        System.out.print("Course ID: ");
        int cid = scanner.nextInt();

        checkExistence(sid, cid);

        enrollmentMap.computeIfAbsent(sid, k -> new ArrayList<>()).add(cid);

        new EnrollmentProcessor(sid, cid).start();
    }

    private static void displayStudents() {
        studentMap.values().forEach(System.out::println);
    }

    private static void displayEnrollments() {
        enrollmentMap.forEach((sid, list) ->
                System.out.println("Student " + sid + " -> " + list));
    }

    private static void saveToFile() {
        try (PrintWriter pw = new PrintWriter("students.txt")) {
            for (Student s : studentMap.values()) {
                pw.println(s.studentId + "," + s.name + "," + s.email);
            }
            System.out.println("Saved successfully!");
        } catch (Exception e) {
            System.out.println("File error!");
        }
    }

    private static void exitSystem() {
        System.out.println("Exiting...");
        System.exit(0);
    }

    private static void validate(String name, String email) throws InvalidDataException {
        if (name.isEmpty() || email.isEmpty()) {
            throw new InvalidDataException("Fields cannot be empty!");
        }
    }

    private static void checkExistence(int sid, int cid) throws InvalidDataException {
        if (!studentMap.containsKey(sid)) {
            throw new InvalidDataException("Student not found!");
        }
        if (!courseMap.containsKey(cid)) {
            throw new InvalidDataException("Course not found!");
        }
    }
}

// ------------------ MODELS ------------------

class Student {
    int studentId;
    String name;
    String email;

    Student(int id, String name, String email) {
        this.studentId = id;
        this.name = name;
        this.email = email;
    }

    public String toString() {
        return studentId + " - " + name + " - " + email;
    }
}

class Course {
    int courseId;
    String courseName;
    double fee;

    Course(int id, String name, double fee) {
        this.courseId = id;
        this.courseName = name;
        this.fee = fee;
    }

    public String toString() {
        return courseId + " - " + courseName + " - Fee: " + fee;
    }
}

// ------------------ THREAD ------------------

class EnrollmentProcessor extends Thread {
    int sid, cid;

    EnrollmentProcessor(int sid, int cid) {
        this.sid = sid;
        this.cid = cid;
    }

    public void run() {
        try {
            System.out.println("Processing...");
            Thread.sleep(2000);
            System.out.println("Done: Student " + sid + " enrolled in Course " + cid);
        } catch (InterruptedException e) {
            System.out.println("Thread error!");
        }
    }
}

// ------------------ EXCEPTION ------------------

class InvalidDataException extends Exception {
    InvalidDataException(String msg) {
        super(msg);
    }
}
