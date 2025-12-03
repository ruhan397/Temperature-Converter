import javax.swing.*;
import java.awt.*;

public class Step2 {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Temperature Converter");
        frame.setSize(500, 400);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setBackground(new Color(135, 206, 250));

        String[] units = {"Celsius", "Fahrenheit", "Kelvin"};

        int rightMargin = 450;

        // ----- FROM SECTION -----
        JLabel fromLabel = new JLabel("From:");
        fromLabel.setBounds(280, 100, 60, 30);
        fromLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        frame.add(fromLabel);

        JComboBox<String> fromBox = new JComboBox<>(units);
        fromBox.setBounds(330, 100, 150, 30);
        fromBox.setFont(new Font("Arial", Font.PLAIN, 14));
        frame.add(fromBox);

        // ----- TO SECTION -----
        JLabel toLabel = new JLabel("To:");
        toLabel.setBounds(290, 160, 60, 30);
        toLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        frame.add(toLabel);

        JComboBox<String> toBox = new JComboBox<>(units);
        toBox.setBounds(330, 160, 150, 30);
        toBox.setFont(new Font("Arial", Font.PLAIN, 14));
        frame.add(toBox);

        // ----- INPUT FIELD -----
        JTextField inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 14));
        inputField.setHorizontalAlignment(JTextField.CENTER);
        inputField.setBounds(rightMargin - 130, 230, 150, 30);
        frame.add(inputField);

        // ----- BUTTON -----
        JButton convertBtn = new JButton("Convert");
        convertBtn.setFont(new Font("Arial", Font.BOLD, 14));
        convertBtn.setBounds(rightMargin - 115, 270, 120, 30);
        frame.add(convertBtn);

        // ----- IMAGE -----
        ImageIcon icon1 = new ImageIcon("src/Sylhet Weather Update .jpeg");
        Image image1 = icon1.getImage();
        Image newImage1 = image1.getScaledInstance(170, 170, Image.SCALE_SMOOTH);
        JLabel st = new JLabel(new ImageIcon(newImage1));
        st.setBounds(48, 82, 170, 170);
        st.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1));
        frame.add(st);

        frame.setVisible(true);
    }
}