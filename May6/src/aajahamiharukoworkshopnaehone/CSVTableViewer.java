package aajahamiharukoworkshopnaehone;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;

public class CSVTableViewer extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				CSVTableViewer frame = new CSVTableViewer();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	/**
	 * Create the frame and load CSV data into JTable.
	 */
	public CSVTableViewer() {
		setTitle("CSV Data Viewer");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 700, 400);
		contentPane = new JPanel(new BorderLayout());
		setContentPane(contentPane);

		table = new JTable();
		JScrollPane scrollPane = new JScrollPane(table);
		contentPane.add(scrollPane, BorderLayout.CENTER);

		loadCSVData("data.csv"); 
	}

	private void loadCSVData(String filePath) {
		try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
			String headerLine = br.readLine();
			if (headerLine == null) {
				JOptionPane.showMessageDialog(this, "CSV file is empty.");
				return;
			}

			String[] columnNames = headerLine.split(",");
			DefaultTableModel model = new DefaultTableModel(columnNames, 0);

			String line;
			while ((line = br.readLine()) != null) {
				String[] row = line.split(",", -1); 
				model.addRow(row);
			}

			table.setModel(model);

		} catch (IOException e) {
			JOptionPane.showMessageDialog(this, "Error reading CSV file: " + e.getMessage());
		}
	}
}
