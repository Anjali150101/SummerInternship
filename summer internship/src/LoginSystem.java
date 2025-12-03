import java.io.*;
import java.util.*;

public class LoginSystem {

    static final String FILE_NAME = "users.txt";
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Create file if not exists
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) file.createNewFile();
        } catch (Exception e) {
            System.out.println("Error creating file: " + e);
        }

        while (true) {
            System.out.println("\n===== FILE BASED LOGIN SYSTEM =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt(); 
            sc.nextLine();  // FIX: Clear newline

            switch (ch) {
                case 1: registerUser(); break;
                case 2: loginUser(); break;
                case 3: System.exit(0);
                default: System.out.println("Invalid Choice!");
            }
        }
    }

    // Register new user
    public static void registerUser() {
        try {
            System.out.print("Enter username: ");
            String username = sc.nextLine();

            System.out.print("Enter password: ");
            String password = sc.nextLine();

            if (userExists(username)) {
                System.out.println("Username already exists! Try another.");
                return;
            }

            BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true));
            bw.write(username + "," + password);
            bw.newLine();
            bw.close();

            System.out.println("User Registered Successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    // Login existing user
    public static void loginUser() {
        try {
            System.out.print("Enter username: ");
            String username = sc.nextLine();

            System.out.print("Enter password: ");
            String password = sc.nextLine();

            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data[0].equals(username) && data[1].equals(password)) {
                    found = true;
                    break;
                }
            }
            br.close();

            if (found) {
                System.out.println("Login Successful! Welcome " + username);
            } else {
                System.out.println("Invalid Username or Password!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    // Check if user exists
    public static boolean userExists(String username) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data[0].equals(username)) {
                    br.close();
                    return true;
                }
            }
            br.close();

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
        return false;
    }
}
