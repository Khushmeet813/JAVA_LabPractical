package Practical_15;


import java.sql.*;

public class Main {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/CollegeDB";
        String username = "root";
        String password = "";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                url, username, password
            );

            // ResultSetMetaData
            String sql = "SELECT * FROM Student";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            ResultSetMetaData rsmd = rs.getMetaData();

            System.out.println("===== RESULT SET METADATA =====");

            int count = rsmd.getColumnCount();

            System.out.println("Total Columns: " + count);

            for (int i = 1; i <= count; i++) {

                System.out.println("\nColumn Number: " + i);

                System.out.println(
                    "Column Name: " + rsmd.getColumnName(i)
                );

                System.out.println(
                    "Column Type: " + rsmd.getColumnTypeName(i)
                );

                System.out.println(
                    "Table Name: " + rsmd.getTableName(i)
                );
            }

            // DatabaseMetaData
            DatabaseMetaData dbmd = con.getMetaData();

            System.out.println("\n===== DATABASE METADATA =====");

            System.out.println(
                "Database Product: " + dbmd.getDatabaseProductName()
            );

            System.out.println(
                "Database Version: " + dbmd.getDatabaseProductVersion()
            );

            System.out.println(
                "JDBC Driver Name: " + dbmd.getDriverName()
            );

            System.out.println(
                "JDBC Driver Version: " + dbmd.getDriverVersion()
            );

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
