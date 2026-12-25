import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.DecimalFormat;

/**
 * Question 10: Swing Temperature Converter GUI
 * Converts temperatures between Celsius and Fahrenheit with input validation.
 */
public class Main extends JFrame implements ActionListener {
    JTextField t1;
    JLabel result;
    JButton b1, b2, b3;

    Main() {
        setTitle("Temperature Converter");
        setSize(350, 250);
        setLayout(new FlowLayout());

        add(new JLabel("Enter Temperature:"));
        t1 = new JTextField(10);
        add(t1);

        b1 = new JButton("C to F");
        b2 = new JButton("F to C");
        b3 = new JButton("Clear");

        add(b1);
        add(b2);
        add(b3);

        result = new JLabel("Result:");
        add(result);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b3) {
            t1.setText("");
            result.setText("Result:");
            return;
        }

        try {
            if (t1.getText().trim().isEmpty()) {
                result.setText("Please enter a temperature value.");
                return;
            }

            double temp = Double.parseDouble(t1.getText());
            double ans;

            if (e.getSource() == b1) {
                ans = (temp * 9 / 5) + 32;
                result.setText("Result: " + new DecimalFormat("0.0#").format(ans) + " °F");
            } else {
                ans = (temp - 32) * 5 / 9;
                result.setText("Result: " + new DecimalFormat("0.0#").format(ans) + " °C");
            }
        } catch (NumberFormatException ex) {
            result.setText("Invalid input! Enter a numeric value.");
        }
    }

    public static void main(String[] args) {
        new Main();
    }
}
