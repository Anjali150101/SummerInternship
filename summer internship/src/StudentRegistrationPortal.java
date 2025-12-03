import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class StudentRegistrationPortal extends JFrame implements ActionListener {

    JTextField nameField, rollField, branchField, emailField;
    JButton registerBtn, viewBtn;

    public StudentRegistrationPortal() {
        setTitle("Student Registration Portal");
        setSize(400, 400);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel title = new JLabel("Student Registration Portal");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setBounds(60, 10, 300, 30);
        add(title);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(40, 70, 100, 30);
        nameField = new JTextField();
        nameField.setBounds(150, 70, 180, 30);
        add(nameLabel);
        add(nameField);

        JLabel rollLabel = new JLabel("Roll No:");
        rollLabel.setBounds(40, 110, 100, 30);
        rollField = new JTextField();
        rollField.setBounds(150, 110, 180, 30);
        add(rollLabel);
        add(rollField);

        JLabel branchLabel = new JLabel("Branch:");
        branchLabel.setBounds(40, 150, 100, 30);
        branchField = new JTextField();
        branchField.setBounds(150, 150, 180, 30);
        add(branchLabel);
        add(branchField);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(40, 190, 100, 30);
        emailField = new JTextField();
        emailField.setBounds(150, 190, 180, 30);
        add(emailLabel);
        add(emailField);

        registerBtn = new JButton("Register");
        registerBtn.setBounds(80, 250, 100, 40);
        registerBtn.addActionListener(this);

        viewBtn = new JButton("View Students");
        viewBtn.setBounds(200, 250, 140, 40);
        viewBtn.addActionListener(this);

        add(registerBtn);
        add(viewBtn);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == registerBtn) {

            String name = nameField.getText();
            String roll = rollField.getText();
            String branch = branchField.getText();
            String email = emailField.getText();

            if (name.isEmpty() || roll.isEmpty() || branch.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!");
                return;
            }

            try {
                FileWriter fw = new FileWriter("students.txt", true);
                fw.write(name + "," + roll + "," + branch + "," + email + "\n");
                fw.close();

                JOptionPane.showMessageDialog(this, "Student Registered Successfully!");

                nameField.setText("");
                rollField.setText("");
                branchField.setText("");
                emailField.setText("");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex);
            }
        }

        if (e.getSource() == viewBtn) {
            try {
                File file = new File("students.txt");
                if (!file.exists()) {
                    JOptionPane.showMessageDialog(this, "No Students Registered Yet!");
                    return;
                }

                BufferedReader br = new BufferedReader(new FileReader(file));
                StringBuilder data = new StringBuilder();
                String line;

                while ((line = br.readLine()) != null) {
                    String[] s = line.split(",");
                    data.append("Name: ").append(s[0])
                        .append("\nRoll No: ").append(s[1])
                        .append("\nBranch: ").append(s[2])
                        .append("\nEmail: ").append(s[3])
                        .append("\n-------------------------\n");
                }
                br.close();

                JTextArea textArea = new JTextArea(data.toString());
                textArea.setEditable(false);
                JScrollPane scrollPane = new JScrollPane(textArea);

                JOptionPane.showMessageDialog(this, scrollPane, "Registered Students", JOptionPane.INFORMATION_MESSAGE);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex);
            }
        }
    }

    public static void main(String[] args) {
        new StudentRegistrationPortal();
    }
}
