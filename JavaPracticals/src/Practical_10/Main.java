package Practical_10;


import java.sql.*;

public class Main {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/CollegeDb";
        String username = "root";
        String password = "";

        try {

            // Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish Connection
            try (Connection con =
                    DriverManager.getConnection(url, username, password)) {

                System.out.println("Database Connected Successfully!");

                // Create Statement
                try (Statement stmt = con.createStatement()) {

                    // Insert records
                    String insert1 =
                            "INSERT INTO Student VALUES (1, 'Rahul', 'Java', 85)";

                    String insert2 =
                            "INSERT INTO Student VALUES (2, 'Aman', 'Python', 90)";

                    String insert3 =
                            "INSERT INTO Student VALUES (3, 'Priya', 'Java', 95)";

                    stmt.executeUpdate(insert1);
                    stmt.executeUpdate(insert2);
                    stmt.executeUpdate(insert3);

                    System.out.println("Records Inserted Successfully!");

                    // Select records
                    String query = "SELECT * FROM Student";

                    try (ResultSet rs = stmt.executeQuery(query)) {

                        System.out.println("\nStudent Records:");

                        while (rs.next()) {

                            System.out.println("ID: " + rs.getInt("id"));

                            System.out.println("Name: " + rs.getString("name"));

                            System.out.println("Course: " + rs.getString("course"));

                            System.out.println("Marks: " + rs.getDouble("marks"));

                            System.out.println("----------------------");
                        }
                    }
                }
            }

        } catch (Exception e) {

            System.out.println(e);
        }
    }
}
