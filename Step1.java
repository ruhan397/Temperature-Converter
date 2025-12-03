import javax.swing.*;
import java.awt.Font;

public class Step1 {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Temperature Converter");
        frame.setSize(500, 400);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        String[] units = {"Celsius", "Fahrenheit", "Kelvin"};

        JLabel fromLabel = new JLabel("From:");
        fromLabel.setBounds(100, 100, 80, 40);
        fromLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        frame.add(fromLabel);

        JComboBox<String> fromBox = new JComboBox<>(units);
        fromBox.setBounds(200, 100, 200, 40);
        fromBox.setFont(new Font("Arial", Font.PLAIN, 18));
        frame.add(fromBox);

        JLabel toLabel = new JLabel("To:");
        toLabel.setBounds(100, 170, 80, 40);
        toLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        frame.add(toLabel);

        JComboBox<String> toBox = new JComboBox<>(units);
        toBox.setBounds(200, 170, 200, 40);
        toBox.setFont(new Font("Arial", Font.PLAIN, 18));
        frame.add(toBox);

        frame.setLocationRelativeTo(null);

        frame.setVisible(true);
    }
}