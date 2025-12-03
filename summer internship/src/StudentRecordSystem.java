import java.sql.*;
import java.util.Scanner;

public class StudentRecordSystem {

    static final String URL = "jdbc:mysql://localhost:3306/studentdb";
    static final String USER = "root"; 
    static final String PASS = "Anju1501";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== STUDENT RECORD SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1: addStudent(); break;
                case 2: viewStudents(); break;
                case 3: searchStudent(); break;
                case 4: updateStudent(); break;
                case 5: deleteStudent(); break;
                case 6: System.exit(0);
                default: System.out.println("Invalid Choice!");
            }
        }
    }

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public static void addStudent() {
        try (Connection con = getConnection(); Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter Roll No: ");
            int roll = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Branch: ");
            String branch = sc.nextLine();
            System.out.print("Enter Marks: ");
            int marks = sc.nextInt();

            String sql = "INSERT INTO students VALUES(?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, roll);
            ps.setString(2, name);
            ps.setString(3, branch);
            ps.setInt(4, marks);

            ps.executeUpdate();
            System.out.println("Student Added Successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    public static void viewStudents() {
        try (Connection con = getConnection()) {
            String sql = "SELECT * FROM students";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\nROLL\tNAME\tBRANCH\tMARKS");
            while (rs.next()) {
                System.out.println(rs.getInt(1) + "\t" +
                                   rs.getString(2) + "\t" +
                                   rs.getString(3) + "\t" +
                                   rs.getInt(4));
            }

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    public static void searchStudent() {
        try (Connection con = getConnection(); Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter Roll No to Search: ");
            int roll = sc.nextInt();

            String sql = "SELECT * FROM students WHERE rollno=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, roll);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Roll: " + rs.getInt(1));
                System.out.println("Name: " + rs.getString(2));
                System.out.println("Branch: " + rs.getString(3));
                System.out.println("Marks: " + rs.getInt(4));
            } else {
                System.out.println("Student Not Found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    public static void updateStudent() {
        try (Connection con = getConnection(); Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter Roll No to Update: ");
            int roll = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Name: ");
            String name = sc.nextLine();
            System.out.print("Enter New Branch: ");
            String branch = sc.nextLine();
            System.out.print("Enter New Marks: ");
            int marks = sc.nextInt();

            String sql = "UPDATE students SET name=?, branch=?, marks=? WHERE rollno=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, branch);
            ps.setInt(3, marks);
            ps.setInt(4, roll);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Record Updated!");
            else
                System.out.println("Student Not Found!");

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    public static void deleteStudent() {
        try (Connection con = getConnection(); Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter Roll No to Delete: ");
            int roll = sc.nextInt();

            String sql = "DELETE FROM students WHERE rollno=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, roll);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Record Deleted!");
            else
                System.out.println("Student Not Found!");

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}
