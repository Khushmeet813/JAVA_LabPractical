package Practical_14;


import java.sql.*;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/CollegeDB";
        String username = "root";
        String password = "";

        ArrayList<Student> students = new ArrayList<>();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                url, username, password
            );

            String sql = "SELECT * FROM Student";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                int id = rs.getInt("id");
                String name = rs.getString("name");
                String course = rs.getString("course");
                double marks = rs.getDouble("marks");

                Student s = new Student(id, name, course, marks);

                students.add(s);
            }

            System.out.println("Student Records:");

            System.out.println("ID  Name  Course  Marks");

            for (Student s : students) {
                s.display();
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
