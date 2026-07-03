import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] studentID = new int[10];
        String[] fullName = new String[10];
        int[] age = new int[10];
        String[] course = new String[10];
        double[] grade = new double[10];
        boolean[] enrolled = new boolean[10];

        int count = 0;
        int choice = 0;

        while (choice != 5) {

            System.out.println("\n===== STUDENT INFORMATION SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. View Statistics");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:

                    if (count == 10) {
                        System.out.println("Student list is full!");
                        break;
                    }

                    System.out.print("Student ID: ");
                    studentID[count] = input.nextInt();
                    input.nextLine();

                    System.out.print("Full Name: ");
                    fullName[count] = input.nextLine();

                    do {
                        System.out.print("Age: ");
                        age[count] = input.nextInt();

                        if (age[count] <= 0) {
                            System.out.println("Invalid age!");
                        }

                    } while (age[count] <= 0);

                    input.nextLine();

                    System.out.print("Course: ");
                    course[count] = input.nextLine();

                    do {
                        System.out.print("Grade: ");
                        grade[count] = input.nextDouble();

                        if (grade[count] < 0 || grade[count] > 100) {
                            System.out.println("Grade must be between 0 and 100.");
                        }

                    } while (grade[count] < 0 || grade[count] > 100);

                    System.out.print("Enrolled (true/false): ");
                    enrolled[count] = input.nextBoolean();

                    count++;

                    System.out.println("Student added successfully!");
                    break;

                case 2:

                    if (count == 0) {
                        System.out.println("No students found.");
                    } else {

                        System.out.println("\n===== STUDENT LIST =====");

                        for (int i = 0; i < count; i++) {

                            System.out.println("-----------------------------");
                            System.out.println("Student ID : " + studentID[i]);
                            System.out.println("Name       : " + fullName[i]);
                            System.out.println("Age        : " + age[i]);
                            System.out.println("Course     : " + course[i]);
                            System.out.println("Grade      : " + grade[i]);
                            System.out.println("Enrolled   : " + enrolled[i]);

                            if (grade[i] >= 90) {
                                System.out.println("Standing   : Dean's Lister");
                            } else if (grade[i] >= 75) {
                                System.out.println("Standing   : Passed");
                            } else {
                                System.out.println("Standing   : Failed");
                            }
                        }
                    }

                    break;

                case 3:

                    if (count == 0) {
                        System.out.println("No students available.");
                        break;
                    }

                    System.out.print("Enter Student ID: ");
                    int searchID = input.nextInt();

                    boolean found = false;

                    for (int i = 0; i < count; i++) {

                        if (studentID[i] == searchID) {

                            System.out.println("\nStudent Found!");
                            System.out.println("ID: " + studentID[i]);
                            System.out.println("Name: " + fullName[i]);
                            System.out.println("Age: " + age[i]);
                            System.out.println("Course: " + course[i]);
                            System.out.println("Grade: " + grade[i]);
                            System.out.println("Enrolled: " + enrolled[i]);

                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found.");
                    }

                    break;

                case 4:

                    if (count == 0) {
                        System.out.println("No records available.");
                        break;
                    }

                    double total = 0;
                    double highest = grade[0];
                    String topStudent = fullName[0];

                    for (int i = 0; i < count; i++) {

                        total += grade[i];

                        if (grade[i] > highest) {
                            highest = grade[i];
                            topStudent = fullName[i];
                        }
                    }

                    double average = total / count;

                    System.out.println("\n===== STATISTICS =====");
                    System.out.println("Total Students : " + count);
                    System.out.println("Average Grade  : " + average);
                    System.out.println("Top Student    : " + topStudent);
                    System.out.println("Highest Grade  : " + highest);

                    break;

                case 5:
                    System.out.println("Thank you for using the Student Information System!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        }

        input.close();
    }
}