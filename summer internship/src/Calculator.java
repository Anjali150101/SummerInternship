import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener {

    JTextField display;
    double num1 = 0, num2 = 0, result = 0;
    String operator = "";

    public Calculator() {
        setTitle("GUI Calculator");
        setSize(350, 450);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        display = new JTextField();
        display.setBounds(20, 20, 300, 50);
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        display.setFont(new Font("Arial", Font.BOLD, 20));
        add(display);

        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", "C", "=", "+"
        };

        int x = 20, y = 100;

        for (int i = 0; i < buttons.length; i++) {
            JButton btn = new JButton(buttons[i]);
            btn.setBounds(x, y, 70, 50);
            btn.setFont(new Font("Arial", Font.BOLD, 18));
            btn.addActionListener(this);
            add(btn);

            x += 75;
            if ((i + 1) % 4 == 0) {
                x = 20;
                y += 60;
            }
        }

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String value = e.getActionCommand();

        if (value.matches("[0-9]")) {  
            display.setText(display.getText() + value);
        }
        else if (value.equals("C")) {
            display.setText("");
        }
        else if (value.equals("=")) {
            num2 = Double.parseDouble(display.getText());

            switch (operator) {
                case "+": result = num1 + num2; break;
                case "-": result = num1 - num2; break;
                case "*": result = num1 * num2; break;
                case "/": result = num2 != 0 ? num1 / num2 : 0; break;
            }
            display.setText("" + result);
        } 
        else { 
            num1 = Double.parseDouble(display.getText());
            operator = value;
            display.setText("");
        }
    }

    public static void main(String[] args) {
        new Calculator();
    }
}
