import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class EnrollmentApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();
        ArrayList<Course> courses = new ArrayList<>();
        HashMap<String, ArrayList<String>> enrollments = new HashMap<>();

        String[] validPrograms = {"BSIT", "BSCS"};

        int choice = -1;

        while (choice != 0) {
            printMenu();

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input.");
                continue;
            }

            switch (choice) {

                case 1:

                    System.out.println("\n--- REGISTER STUDENT ---");
                    System.out.print("Student ID: ");
                    String id = sc.nextLine();

                    if (findStudent(students, id) != null) {
                        System.out.println("Student ID already exists.");
                        break;
                    }

                    System.out.print("Full Name: ");
                    String name = sc.nextLine();

                    System.out.print("Program: ");
                    String program = sc.nextLine();

                    boolean validProgram = false;
                    for (String p : validPrograms) {
                        if (p.equalsIgnoreCase(program)) {
                            validProgram = true;
                            program = p;
                            break;
                        }
                    }

                    if (!validProgram) {
                        System.out.println("Invalid Program.");
                        break;
                    }

                    System.out.print("Year Level: ");
                    int year = Integer.parseInt(sc.nextLine());

                    if (year < 1 || year > 4) {
                        System.out.println("Invalid Year Level.");
                        break;
                    }

                    students.add(new Student(id, name, program, year));
                    System.out.println("[OK] Student Registered!");
                    break;

                case 2:

                    System.out.println("\n--- ADD COURSE ---");
                    System.out.print("Course Code: ");
                    String code = sc.nextLine();

                    if (findCourse(courses, code) != null) {
                        System.out.println("Course already exists.");
                        break;
                    }

                    System.out.print("Title: ");
                    String title = sc.nextLine();

                    System.out.print("Units: ");
                    int units = Integer.parseInt(sc.nextLine());

                    System.out.print("Capacity: ");
                    int capacity = Integer.parseInt(sc.nextLine());

                    courses.add(new Course(code, title, units, capacity));
                    System.out.println("[OK] Course Added!");
                    break;

                case 3:

                    System.out.println("\n--- ENROLL STUDENT ---");
                    System.out.print("Student ID: ");
                    String sid = sc.nextLine();

                    Student student = findStudent(students, sid);

                    if (student == null) {
                        System.out.println("Student not found.");
                        break;
                    }

                    System.out.print("Course Code: ");
                    String ccode = sc.nextLine();

                    Course course = findCourse(courses, ccode);

                    if (course == null) {
                        System.out.println("Course not found.");
                        break;
                    }

                    if (course.isFull()) {
                        System.out.println("Course is Full.");
                        break;
                    }

                    enrollments.putIfAbsent(sid, new ArrayList<>());

                    if (enrollments.get(sid).contains(ccode)) {
                        System.out.println("Already Enrolled.");
                        break;
                    }

                    enrollments.get(sid).add(ccode);
                    course.addOneEnrollee();

                    System.out.println("[OK] Enrolled Successfully!");
                    break;

                case 4:

                    System.out.println("\n--- STUDENTS ---");

                    if (students.isEmpty()) {
                        System.out.println("No students yet.");
                    } else {
                        for (Student s : students) {
                            System.out.println(s.describe());
                        }
                    }

                    break;

                case 5:

                    System.out.println("\n--- COURSES ---");

                    if (courses.isEmpty()) {
                        System.out.println("No courses yet.");
                    } else {
                        for (Course c : courses) {
                            System.out.println(
}
