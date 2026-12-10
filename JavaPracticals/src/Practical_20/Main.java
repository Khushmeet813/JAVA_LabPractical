package Practical_20;

import java.util.*;
import java.io.*;

public class Main {

    public static void main(String[] args) {

        // Part 1: Generic Box

        Box<String> stringBox = new Box<>();
        stringBox.store("Hello Java");
        System.out.println("String Box: " + stringBox.get());

        Box<Integer> integerBox = new Box<>();
        integerBox.store(100);
        System.out.println("Integer Box: " + integerBox.get());

        Box<Student> studentBox = new Box<>();
        studentBox.store(new Student(101, "Rahul", 85));
        System.out.println("Student Box: " + studentBox.get());


        // Part 2: Read CSV File

        ArrayList<Student> students = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new FileReader("student.csv"))) {

            String line;

            while ((line = br.readLine()) != null) {

                try {
                    String[] data = line.split(",");

                    if (data.length != 3) {
                        System.out.println("Invalid record: " + line);
                        continue;
                    }

                    int id = Integer.parseInt(data[0].trim());
                    String name = data[1].trim();
                    double marks = Double.parseDouble(data[2].trim());

                    if (id <= 0 || name.isEmpty() ||
                            marks < 0 || marks > 100) {

                        System.out.println("Invalid record: " + line);
                        continue;
                    }

                    students.add(new Student(id, name, marks));

                } catch (NumberFormatException e) {
                    System.out.println("Invalid data: " + line);
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }


        // Part 3: Display Students

        System.out.println("\nStudents Read from File:");

        for (Student s : students) {
            System.out.println(s);
        }


        // Part 4: Search Student

        int searchId = 102;
        Student found = null;

        for (Student s : students) {

            if (s.id == searchId) {
                found = s;
                break;
            }
        }

        if (found != null) {

            System.out.println("\nStudent Found: " + found);

            // Update Student Marks

            found.marks = 90;

            System.out.println("Student Updated: " + found);

        } else {

            System.out.println("\nStudent Not Found");
        }


        // Part 5: Write Updated Records to Another File

        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter("updated_students.csv"))) {

            for (Student s : students) {

                bw.write(s.id + "," + s.name + "," + s.marks);
                bw.newLine();
            }

            System.out.println("\nUpdated records saved successfully.");

        } catch (IOException e) {

            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}