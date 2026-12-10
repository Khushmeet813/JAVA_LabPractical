package Practical_12;


import java.sql.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/CollegeDB";
        String username = "root";
        String password = "";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                url, username, password
            );

int choice;

do {
    System.out.println("\n--- STUDENT MANAGEMENT ---");
    System.out.println("1. Insert Student");
    System.out.println("2. Search Student");
    System.out.println("3. Update Student Marks");
    System.out.println("4. Display All Students");
    System.out.println("5. Exit");
    System.out.print("Enter choice: ");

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

            int inserted = ps1.executeUpdate();

            System.out.println(inserted + " record inserted.");

            ps1.close();
            break;

        case 2:
            System.out.print("Enter Student ID to search: ");
            int searchId = sc.nextInt();

            String searchSQL =
                "SELECT * FROM Student WHERE id = ?";

            PreparedStatement ps2 =
                con.prepareStatement(searchSQL);

            ps2.setInt(1, searchId);

            ResultSet rs = ps2.executeQuery();

            if (rs.next()) {
                System.out.println("Student Found!");
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Course: " + rs.getString("course"));
                System.out.println("Marks: " + rs.getDouble("marks"));
            } else {
                System.out.println("Student not found.");
            }

            rs.close();
            ps2.close();
            break;

        case 3:
            System.out.print("Enter Student ID: ");
            int updateId = sc.nextInt();

            System.out.print("Enter New Marks: ");
            double newMarks = sc.nextDouble();

            String updateSQL =
                "UPDATE Student SET marks = ? WHERE id = ?";

            PreparedStatement ps3 =
                con.prepareStatement(updateSQL);

            ps3.setDouble(1, newMarks);
            ps3.setInt(2, updateId);

            int updated = ps3.executeUpdate();

            System.out.println(updated + " record updated.");

            ps3.close();
            break;

        case 4:
            String displaySQL = "SELECT * FROM Student";

            PreparedStatement ps4 =
                con.prepareStatement(displaySQL);

            ResultSet rs2 = ps4.executeQuery();

            while (rs2.next()) {
                System.out.println(
                    rs2.getInt("id") + " " +
                    rs2.getString("name") + " " +
                    rs2.getString("course") + " " +
                    rs2.getDouble("marks")
                );
            }

            rs2.close();
            ps4.close();
            break;

        case 5:
            System.out.println("Program ended.");
            break;

        default:
            System.out.println("Invalid choice.");
    }

            } while (choice != 5);

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
