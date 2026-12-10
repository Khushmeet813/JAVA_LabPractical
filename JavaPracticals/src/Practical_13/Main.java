package Practical_13;


import java.sql.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/CollegeDB";
        String username = "root";
        String password = "your_password";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                url, username, password
            );

    int choice;

    do {
        System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
        System.out.println("1. Add Student");
        System.out.println("2. Display All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");

        System.out.print("Enter your choice: ");
        choice = sc.nextInt();

        switch (choice) {

            case 1:
                System.out.print("Enter ID: ");
                int id = sc.nextInt();

                sc.nextLine();

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Course: ");
                String course = sc.nextLine();

                System.out.print("Enter Marks: ");
                double marks = sc.nextDouble();

                String insertSQL =
                    "INSERT INTO Student VALUES (?, ?, ?, ?)";

                PreparedStatement ps1 =
                    con.prepareStatement(insertSQL);

                ps1.setInt(1, id);
                ps1.setString(2, name);
                ps1.setString(3, course);
                ps1.setDouble(4, marks);

                int added = ps1.executeUpdate();

                System.out.println(added + " student added.");

                ps1.close();
                break;

            case 2:
                String displaySQL = "SELECT * FROM Student";

                PreparedStatement ps2 =
                    con.prepareStatement(displaySQL);

                ResultSet rs1 = ps2.executeQuery();

                System.out.println("\nID  Name  Course  Marks");

                while (rs1.next()) {
                    System.out.println(
                        rs1.getInt("id") + "  " +
                        rs1.getString("name") + "  " +
                        rs1.getString("course") + "  " +
                        rs1.getDouble("marks")
                    );
                }

                rs1.close();
                ps2.close();
                break;

            case 3:
                System.out.print("Enter Student ID: ");
                int searchId = sc.nextInt();

                String searchSQL =
                    "SELECT * FROM Student WHERE id = ?";

                PreparedStatement ps3 =
                    con.prepareStatement(searchSQL);

                ps3.setInt(1, searchId);

                ResultSet rs2 = ps3.executeQuery();

                if (rs2.next()) {
                    System.out.println("Student Found!");
                    System.out.println("ID: " + rs2.getInt("id"));
                    System.out.println("Name: " + rs2.getString("name"));
                    System.out.println("Course: " + rs2.getString("course"));
                    System.out.println("Marks: " + rs2.getDouble("marks"));
                } else {
                    System.out.println("Student not found.");
                }

                rs2.close();
                ps3.close();
                break;

            case 4:
                System.out.print("Enter Student ID to update: ");
                int updateId = sc.nextInt();

                sc.nextLine();

                System.out.print("Enter New Name: ");
                String newName = sc.nextLine();

                System.out.print("Enter New Course: ");
                String newCourse = sc.nextLine();

                System.out.print("Enter New Marks: ");
                double newMarks = sc.nextDouble();

                String updateSQL =
                    "UPDATE Student SET name = ?, course = ?, marks = ? WHERE id = ?";

                PreparedStatement ps4 =
                    con.prepareStatement(updateSQL);

                ps4.setString(1, newName);
                ps4.setString(2, newCourse);
                ps4.setDouble(3, newMarks);
                ps4.setInt(4, updateId);

                int updated = ps4.executeUpdate();

                if (updated > 0) {
                    System.out.println("Student updated successfully.");
                } else {
                    System.out.println("Student ID not found.");
                }

                ps4.close();
                break;

            case 5:
                System.out.print("Enter Student ID to delete: ");
                int deleteId = sc.nextInt();

                String deleteSQL =
                    "DELETE FROM Student WHERE id = ?";

                PreparedStatement ps5 =
                    con.prepareStatement(deleteSQL);

                ps5.setInt(1, deleteId);

                int deleted = ps5.executeUpdate();

                if (deleted > 0) {
                    System.out.println("Student deleted successfully.");
                } else {
                    System.out.println("Student ID not found.");
                }

                ps5.close();
                break;

            case 6:
                System.out.println("Thank you! Program ended.");
                break;

            default:
                System.out.println("Invalid choice.");
        }

            } while (choice != 6);

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
