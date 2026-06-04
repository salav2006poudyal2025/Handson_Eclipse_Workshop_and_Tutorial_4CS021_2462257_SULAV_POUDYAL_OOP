package swings;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JTextField;
import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Temperature extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField textField;
    private JTextField textField_1;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Temperature frame = new Temperature();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the frame.
     */
    public Temperature() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);
        contentPane = new JPanel();
        contentPane.setBackground(new Color(0, 255, 255));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

        setContentPane(contentPane);
        contentPane.setLayout(null);
        
        JLabel lblNewLabel_1 = new JLabel("Temp in Celcius");
        lblNewLabel_1.setBounds(31, 69, 118, 23);
        lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 13));
        contentPane.add(lblNewLabel_1);
        
        JLabel lblNewLabel = new JLabel("Temperature Conversion");
        lblNewLabel.setBounds(186, 10, 147, 16);
        lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 13));
        contentPane.add(lblNewLabel);
        
        JButton btnNewButton = new JButton("Convert");
        btnNewButton.setBounds(306, 83, 89, 23);
        btnNewButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                String celcius = textField.getText();
                System.out.println("tem in celsius:" +celcius);
                double c = Double.parseDouble(celcius); 
                double fah = (c * 9/5) +32;
                System.out.println("temin fah:" +fah);
                String fahs = Double.toString(fah);
                textField_1.setText(fahs);
                
                
            }
        });
        btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 13));
        btnNewButton.setBackground(Color.LIGHT_GRAY);
        contentPane.add(btnNewButton);
        
        textField = new JTextField();
        textField.setBounds(173, 67, 96, 20);
        contentPane.add(textField);
        textField.setColumns(10);
        
        JLabel lblNewLabel_1_1 = new JLabel("Temp in Fah");
        lblNewLabel_1_1.setBounds(31, 103, 118, 23);
        lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 13));
        contentPane.add(lblNewLabel_1_1);
        
        textField_1 = new JTextField();
        textField_1.setBounds(173, 105, 96, 20);
        textField_1.setColumns(10);
        contentPane.add(textField_1);
        
        JButton btnNewButton_1 = new JButton("Clear");
        btnNewButton_1.setBounds(173, 170, 89, 23);
        btnNewButton_1.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                textField_1.setText("");
                textField.setText("");
            }
        });
        contentPane.add(btnNewButton_1);
    }
}