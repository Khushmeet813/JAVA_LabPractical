package Practical_16;


import java.sql.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/BankDB";
        String username = "root";
        String password = "";

        Connection con = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                url, username, password
            );

            con.setAutoCommit(false);

            System.out.print("Enter Sender ID: ");
            int sender = sc.nextInt();

            System.out.print("Enter Receiver ID: ");
            int receiver = sc.nextInt();

            System.out.print("Enter Amount: ");
            double amount = sc.nextDouble();

            if (amount <= 0 || sender == receiver) {
                throw new SQLException("Invalid transaction details");
            }

            // First Update: Deduct money
            String sql1 =
                "UPDATE Accounts SET balance = balance - ? " +
                "WHERE account_id = ? AND balance >= ?";

            PreparedStatement ps1 = con.prepareStatement(sql1);

            ps1.setDouble(1, amount);
            ps1.setInt(2, sender);
            ps1.setDouble(3, amount);

            int result1 = ps1.executeUpdate();

            if (result1 == 0) {
                throw new SQLException("Sender not found or insufficient balance");
            }

            // Second Update: Add money
            String sql2 =
                "UPDATE Accounts SET balance = balance + ? " +
                "WHERE account_id = ?";

            PreparedStatement ps2 = con.prepareStatement(sql2);

            ps2.setDouble(1, amount);
            ps2.setInt(2, receiver);

            int result2 = ps2.executeUpdate();

            if (result2 == 0) {
                throw new SQLException("Receiver account not found");
            }

            // Save both updates
            con.commit();

            System.out.println("Money Transfer Successful!");

            ps1.close();
            ps2.close();

        } catch (SQLException e) {

            try {
                if (con != null) {
                    con.rollback();
                    System.out.println("Transaction Rolled Back!");
                }
            } catch (SQLException ex) {
                System.out.println("Rollback Error: " + ex.getMessage());
            }

            System.out.println("SQL State: " + e.getSQLState());
            System.out.println("Error Code: " + e.getErrorCode());
            System.out.println("Error Message: " + e.getMessage());

        } catch (Exception e) {

            try {
                if (con != null) {
                    con.rollback();
                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }

            System.out.println("Error: " + e.getMessage());

        } finally {

            try {
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }

            sc.close();
        }
    }
}
