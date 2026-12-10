package Practical_1;


import java.util.*;

public class Main {

    static ArrayList<Student> students = new ArrayList<>();

    static HashSet<Integer> studentIDs = new HashSet<>();

    static HashSet<String> studentNames = new HashSet<>();

    static HashMap<Integer, Student> studentMap = new HashMap<>();

    // Add Student
    static void addStudent(int rollNo, String name, double marks) {

        if (studentIDs.contains(rollNo)) {
            System.out.println("Student ID already exists!");
            return;
        }

        Student s = new Student(rollNo, name, marks);

        students.add(s);
        studentIDs.add(rollNo);
        studentNames.add(name);
        studentMap.put(rollNo, s);

        System.out.println("Student added successfully!");
    }

    // Display Students
    static void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records found!");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    // Search Student
    static void searchStudent(int rollNo) {

        if (studentMap.containsKey(rollNo)) {
            studentMap.get(rollNo).display();
        } else {
            System.out.println("Student not found!");
        }
    }

    // Update Student
    static void updateStudent(int rollNo, String name, double marks) {

        Student s = studentMap.get(rollNo);

        if (s != null) {

            studentNames.remove(s.name);

            s.name = name;
            s.marks = marks;

            studentNames.add(name);

            System.out.println("Student updated successfully!");

        } else {
            System.out.println("Student not found!");
        }
    }

    // Delete Student
    static void deleteStudent(int rollNo) {

        Student s = studentMap.get(rollNo);

        if (s != null) {

            students.remove(s);
            studentIDs.remove(rollNo);
            studentNames.remove(s.name);
            studentMap.remove(rollNo);

            System.out.println("Student deleted successfully!");

        } else {
            System.out.println("Student not found!");
        }
    }

    // Sort Students by Marks
    static void sortStudents() {

        Collections.sort(students, new Comparator<Student>() {

            public int compare(Student s1, Student s2) {
                return Double.compare(s1.marks, s2.marks);
            }
        });

        System.out.println("Students sorted by marks!");
        displayStudents();
    }

    // Main Method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== STUDENT RECORD MANAGER =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Sort by Marks");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Roll No: ");
                    int roll = sc.nextInt();

                    System.out.print("Enter Name: ");
                    String name = sc.next();

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    addStudent(roll, name, marks);
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    System.out.print("Enter Roll No to search: ");
                    int searchRoll = sc.nextInt();

                    searchStudent(searchRoll);
                    break;

                case 4:
                    System.out.print("Enter Roll No to update: ");
                    int updateRoll = sc.nextInt();

                    System.out.print("Enter New Name: ");
                    String newName = sc.next();

                    System.out.print("Enter New Marks: ");
                    double newMarks = sc.nextDouble();

                    updateStudent(updateRoll, newName, newMarks);
                    break;

                case 5:
                    System.out.print("Enter Roll No to delete: ");
                    int deleteRoll = sc.nextInt();

                    deleteStudent(deleteRoll);
                    break;

                case 6:
                    sortStudents();
                    break;

                case 7:
                    System.out.println("Program terminated!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}
