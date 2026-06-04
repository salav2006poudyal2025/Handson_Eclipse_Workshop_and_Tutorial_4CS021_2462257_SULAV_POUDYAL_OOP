package aajahamiharukoworkshopnaehone;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class UserInputToCSV extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField firstNameField, lastNameField, addressField, contactField, semesterField;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				UserInputToCSV frame = new UserInputToCSV();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public UserInputToCSV() {
		setTitle("User Input Form");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 500, 350);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(240, 240, 240));
		contentPane.setLayout(new GridLayout(6, 2, 10, 10));
		setContentPane(contentPane);

		contentPane.add(new JLabel("First Name:"));
		firstNameField = new JTextField();
		contentPane.add(firstNameField);

		contentPane.add(new JLabel("Last Name:"));
		lastNameField = new JTextField();
		contentPane.add(lastNameField);

		contentPane.add(new JLabel("Address:"));
		addressField = new JTextField();
		contentPane.add(addressField);

		contentPane.add(new JLabel("Contact Number:"));
		contactField = new JTextField();
		contentPane.add(contactField);

		contentPane.add(new JLabel("Semester:"));
		semesterField = new JTextField();
		contentPane.add(semesterField);

		JButton submitButton = new JButton("Submit");
		submitButton.addActionListener(e -> saveToCSV());
		contentPane.add(submitButton);
		contentPane.add(new JLabel("")); 
	}

	private void saveToCSV() {
		String firstName = firstNameField.getText().trim();
		String lastName = lastNameField.getText().trim();
		String address = addressField.getText().trim();
		String contact = contactField.getText().trim();
		String semester = semesterField.getText().trim();

		if (firstName.isEmpty() || lastName.isEmpty() || address.isEmpty() ||
				contact.isEmpty() || semester.isEmpty()) {
			JOptionPane.showMessageDialog(this, "All fields are required.");
			return;
		}

		if (!contact.matches("\\d{7,15}")) {
			JOptionPane.showMessageDialog(this, "Enter a valid contact number (7–15 digits).");
			return;
		}

		try (FileWriter fw = new FileWriter("userdata.csv", true);
			 BufferedWriter bw = new BufferedWriter(fw);
			 PrintWriter out = new PrintWriter(bw)) {

			File file = new File("userdata.csv");
			if (file.length() == 0) {
				out.println("First Name,Last Name,Address,Contact Number,Semester");
			}

			out.println(firstName + "," + lastName + "," + address + "," + contact + "," + semester);
			JOptionPane.showMessageDialog(this, "Data saved to user_data.csv");

			firstNameField.setText("");
			lastNameField.setText("");
			addressField.setText("");
			contactField.setText("");
			semesterField.setText("");

		} catch (IOException ex) {
			JOptionPane.showMessageDialog(this, "Error writing to file: " + ex.getMessage());
		}
	}
}
