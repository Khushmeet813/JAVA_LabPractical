package Practical_11;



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

    try (Connection con =
            DriverManager.getConnection(url, username, password)) {

        System.out.println("Database Connected Successfully!");

        int choice;

        do {

            System.out.println("\n===== STUDENT MANAGEMENT =====");
            System.out.println("1. Insert Student");
            System.out.println("2. Update Student");
            System.out.println("3. Delete Student");
            System.out.println("4. Display Students");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

            case 1:

                System.out.print("Enter ID: ");
                int id = sc.nextInt();

                System.out.print("Enter Name: ");
                String name = sc.next();

                System.out.print("Enter Course: ");
                String course = sc.next();

                System.out.print("Enter Marks: ");
                double marks = sc.nextDouble();

                try (Statement stmt = con.createStatement()) {

                    String sql = "INSERT INTO Student VALUES ("
                            + id + ", '" + name + "', '"
                            + course + "', " + marks + ")";

                    int rows = stmt.executeUpdate(sql);

                    System.out.println(rows + " row inserted.");
                }

                break;

            case 2:

                System.out.print("Enter ID to update: ");
                int updateId = sc.nextInt();

                System.out.print("Enter New Marks: ");
                double newMarks = sc.nextDouble();

                try (Statement stmt = con.createStatement()) {

                    String sql = "UPDATE Student SET marks = "
                            + newMarks + " WHERE id = " + updateId;

                    int rows = stmt.executeUpdate(sql);

                    System.out.println(rows + " row updated.");
                }

                break;

            case 3:

                System.out.print("Enter ID to delete: ");
                int deleteId = sc.nextInt();

                try (Statement stmt = con.createStatement()) {

                    String sql = "DELETE FROM Student WHERE id = "
                            + deleteId;

                    int rows = stmt.executeUpdate(sql);

                    System.out.println(rows + " row deleted.");
                }

                break;

            case 4:

                try (Statement stmt = con.createStatement()) {

                    String sql = "SELECT * FROM Student";

                    try (ResultSet rs = stmt.executeQuery(sql)) {

                        System.out.println("\nStudent Records:");

                        while (rs.next()) {

                            System.out.println("ID: "
                                    + rs.getInt("id"));

                            System.out.println("Name: "
                                    + rs.getString("name"));

                            System.out.println("Course: "
                                    + rs.getString("course"));

                            System.out.println("Marks: "
                                    + rs.getDouble("marks"));

                            System.out.println("-------------------");
                        }
                    }
                }

                break;

            case 5:

                System.out.println("Program terminated!");
                break;

            default:

                System.out.println("Invalid choice!");
                    }

                } while (choice != 5);
            }

        } catch (Exception e) {

            System.out.println(e);
        }

        sc.close();
    }
}
