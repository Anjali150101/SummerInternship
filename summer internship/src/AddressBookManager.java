import java.io.*;
import java.util.*;

public class AddressBookManager {

    static final String FILE_NAME = "contacts.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== ADDRESS BOOK MANAGER =====");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Update Contact");
            System.out.println("5. Delete Contact");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1: addContact(); break;
                case 2: viewContacts(); break;
                case 3: searchContact(); break;
                case 4: updateContact(); break;
                case 5: deleteContact(); break;
                case 6: System.exit(0);
                default: System.out.println("Invalid Choice!");
            }
        }
    }

    // Add new contact
    public static void addContact() {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Phone: ");
            String phone = sc.nextLine();
            System.out.print("Enter Email: ");
            String email = sc.nextLine();
            System.out.print("Enter Address: ");
            String address = sc.nextLine();

            FileWriter fw = new FileWriter(FILE_NAME, true);
            fw.write(name + "," + phone + "," + email + "," + address + "\n");
            fw.close();

            System.out.println("Contact Added Successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    // View all contacts
    public static void viewContacts() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) {
                System.out.println("No Contacts Found!");
                return;
            }

            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String line;

            System.out.println("\nName\tPhone\tEmail\tAddress");
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                System.out.println(data[0] + "\t" + data[1] + "\t" + data[2] + "\t" + data[3]);
            }
            br.close();

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    // Search a contact by name
    public static void searchContact() {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter Name to Search: ");
            String name = sc.nextLine();

            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data[0].equalsIgnoreCase(name)) {
                    System.out.println("Name: " + data[0]);
                    System.out.println("Phone: " + data[1]);
                    System.out.println("Email: " + data[2]);
                    System.out.println("Address: " + data[3]);
                    found = true;
                    break;
                }
            }
            br.close();

            if (!found) {
                System.out.println("Contact Not Found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    // Update contact
    public static void updateContact() {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter Name to Update: ");
            String name = sc.nextLine();

            File file = new File(FILE_NAME);
            if (!file.exists()) {
                System.out.println("No Contacts Available!");
                return;
            }

            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            List<String> contacts = new ArrayList<>();
            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                if (data[0].equalsIgnoreCase(name)) {
                    found = true;

                    System.out.print("Enter New Phone: ");
                    String phone = sc.nextLine();
                    System.out.print("Enter New Email: ");
                    String email = sc.nextLine();
                    System.out.print("Enter New Address: ");
                    String address = sc.nextLine();

                    contacts.add(name + "," + phone + "," + email + "," + address);
                } else {
                    contacts.add(line);
                }
            }
            br.close();

            if (!found) {
                System.out.println("Contact Not Found!");
                return;
            }

            FileWriter fw = new FileWriter(FILE_NAME);
            for (String c : contacts) fw.write(c + "\n");
            fw.close();

            System.out.println("Contact Updated Successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    // Delete contact
    public static void deleteContact() {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter Name to Delete: ");
            String name = sc.nextLine();

            File file = new File(FILE_NAME);
            if (!file.exists()) {
                System.out.println("No Contacts Available!");
                return;
            }

            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            List<String> contacts = new ArrayList<>();
            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                if (data[0].equalsIgnoreCase(name)) {
                    found = true;
                    continue;
                }
                contacts.add(line);
            }
            br.close();

            if (!found) {
                System.out.println("Contact Not Found!");
                return;
            }

            FileWriter fw = new FileWriter(FILE_NAME);
            for (String c : contacts) fw.write(c + "\n");
            fw.close();

            System.out.println("Contact Deleted Successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}
