package swings;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class UserRegistrationForm extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField nameField, ageField, addressField, phoneField;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				UserRegistrationForm frame = new UserRegistrationForm();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public UserRegistrationForm() {
		setTitle("User Registration Form");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 255, 255));
		contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
		setContentPane(contentPane);
		contentPane.setLayout(new GridLayout(5, 2, 10, 10));

		contentPane.add(new JLabel("Name:"));
		nameField = new JTextField();
		contentPane.add(nameField);

		JLabel label = new JLabel("Age:");
		label.setBackground(new Color(0, 255, 255));
		contentPane.add(label);
		ageField = new JTextField();
		contentPane.add(ageField);

		contentPane.add(new JLabel("Address:"));
		addressField = new JTextField();
		contentPane.add(addressField);

		contentPane.add(new JLabel("Phone Number:"));
		phoneField = new JTextField();
		contentPane.add(phoneField);

		JButton submitBtn = new JButton("Submit");
		submitBtn.addActionListener(e -> handleSubmit());
		contentPane.add(submitBtn);

		contentPane.add(new JLabel(""));
	}

	private void handleSubmit() {
		String name = nameField.getText().trim();
		String ageText = ageField.getText().trim();
		String address = addressField.getText().trim();
		String phone = phoneField.getText().trim();

		if (name.isEmpty() || ageText.isEmpty() || address.isEmpty() || phone.isEmpty()) {
			JOptionPane.showMessageDialog(this, "All fields must be filled.");
			return;
		}

		int age;
		try {
			age = Integer.parseInt(ageText);
			if (age <= 0) {
				JOptionPane.showMessageDialog(this, "Age must be a positive number.");
				return;
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "Please enter a valid number for age.");
			return;
		}

		if (!phone.matches("\\d{7,15}")) {
			JOptionPane.showMessageDialog(this, "Enter a valid phone number (7–15 digits).");
			return;
		}

		String message = "Registration Successful!\n\n" +
						 "Name: " + name + "\n" +
						 "Age: " + age + "\n" +
						 "Address: " + address + "\n" +
						 "Phone: " + phone;

		JOptionPane.showMessageDialog(this, message);
	}
}
