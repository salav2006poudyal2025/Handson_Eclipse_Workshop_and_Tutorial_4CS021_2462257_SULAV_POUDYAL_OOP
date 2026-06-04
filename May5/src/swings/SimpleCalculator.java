package swings;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class SimpleCalculator extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField num1Field, num2Field, resultField;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                SimpleCalculator frame = new SimpleCalculator();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    /**
     * Create the frame.
     */
    public SimpleCalculator() {
        setTitle("Simple Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);

        contentPane = new JPanel();
        contentPane.setBackground(new Color(64, 128, 128));
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);
        contentPane.setLayout(new GridLayout(5, 2, 10, 10));

        // Input fields
        contentPane.add(new JLabel("Number 1:"));
        num1Field = new JTextField();
        contentPane.add(num1Field);

        contentPane.add(new JLabel("Number 2:"));
        num2Field = new JTextField();
        contentPane.add(num2Field);

        // Buttons
        JButton addBtn = new JButton("Add (+)");
        JButton subBtn = new JButton("Subtract (-)");
        JButton mulBtn = new JButton("Multiply (×)");
        JButton divBtn = new JButton("Divide (÷)");

        contentPane.add(addBtn);
        contentPane.add(subBtn);
        contentPane.add(mulBtn);
        contentPane.add(divBtn);

        // Result
        contentPane.add(new JLabel("Result:"));
        resultField = new JTextField();
        resultField.setEditable(false);
        contentPane.add(resultField);

        // Action listeners
        addBtn.addActionListener(e -> calculate("+"));
        subBtn.addActionListener(e -> calculate("-"));
        mulBtn.addActionListener(e -> calculate("*"));
        divBtn.addActionListener(e -> calculate("/"));
    }

    private void calculate(String operator) {
        try {
            double num1 = Double.parseDouble(num1Field.getText().trim());
            double num2 = Double.parseDouble(num2Field.getText().trim());
            double result = 0;

            switch (operator) {
                case "+":
                    result = num1 + num2;
                    break;
                case "-":
                    result = num1 - num2;
                    break;
                case "*":
                    result = num1 * num2;
                    break;
                case "/":
                    if (num2 == 0) {
                        JOptionPane.showMessageDialog(this, "Cannot divide by zero!");
                        return;
                    }
                    result = num1 / num2;
                    break;
            }

            resultField.setText(String.valueOf(result));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers.");
        }
    }
}
