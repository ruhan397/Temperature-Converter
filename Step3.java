import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.Timer;
import java.util.TimerTask;

public class Step3 {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Temperature Converter");
            frame.setSize(520, 420);
            frame.setLayout(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.getContentPane().setBackground(new Color(135, 206, 250));

            String[] units = {"Celsius", "Fahrenheit", "Kelvin"};

            // =============== CONVERTER SECTION ===============
            JLabel fromLabel = new JLabel("From:");
            fromLabel.setBounds(280, 80, 60, 30);
            fromLabel.setFont(new Font("Arial", Font.PLAIN, 14));
            frame.add(fromLabel);

            JComboBox<String> fromBox = new JComboBox<>(units);
            fromBox.setBounds(330, 80, 150, 30);
            frame.add(fromBox);

            JLabel toLabel = new JLabel("To:");
            toLabel.setBounds(290, 135, 60, 30);
            toLabel.setFont(new Font("Arial", Font.PLAIN, 14));
            frame.add(toLabel);

            JComboBox<String> toBox = new JComboBox<>(units);
            toBox.setBounds(330, 135, 150, 30);
            frame.add(toBox);

            JTextField inputField = new JTextField();
            inputField.setBounds(330, 190, 150, 30);
            inputField.setHorizontalAlignment(JTextField.CENTER);
            inputField.setFont(new Font("Arial", Font.PLAIN, 16));
            frame.add(inputField);

            JButton convertBtn = new JButton("Convert");
            convertBtn.setBounds(345, 230, 120, 35);
            convertBtn.setFont(new Font("Arial", Font.BOLD, 14));
            frame.add(convertBtn);

            JLabel resultLabel = new JLabel("Enter a value and convert →");
            resultLabel.setBounds(50, 305, 420, 50);
            resultLabel.setFont(new Font("Arial", Font.BOLD, 20));
            resultLabel.setForeground(new Color(0, 70, 140));
            resultLabel.setHorizontalAlignment(JLabel.CENTER);
            frame.add(resultLabel);

            // =============== LIVE WEATHER WIDGET ===============
            JPanel widget = new JPanel(null);
            widget.setBounds(40, 70, 200, 200);
            widget.setBackground(new Color(0, 70, 140));
            widget.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
            frame.add(widget);

            JLabel cityLbl = new JLabel("Sylhet");
            cityLbl.setFont(new Font("Arial", Font.PLAIN, 24));
            cityLbl.setForeground(Color.WHITE);
            cityLbl.setBounds(0, 25, 200, 40);
            cityLbl.setHorizontalAlignment(JLabel.CENTER);
            widget.add(cityLbl);

            JLabel tempLbl = new JLabel("--°");
            tempLbl.setFont(new Font("Arial", Font.PLAIN, 55));
            tempLbl.setForeground(Color.WHITE);
            tempLbl.setBounds(17, 63, 180, 70);
            tempLbl.setHorizontalAlignment(JLabel.CENTER);
            widget.add(tempLbl);

            JLabel condLbl = new JLabel("Loading...");
            condLbl.setFont(new Font("Arial", Font.PLAIN, 20));
            condLbl.setForeground(Color.CYAN);
            condLbl.setBounds(9, 128, 180, 40);
            condLbl.setHorizontalAlignment(JLabel.CENTER);
            widget.add(condLbl);

            // UPDATED EVERY 10 MINUTES
            WeatherFetcher.updateWeather(tempLbl, condLbl);
            Timer timer = new Timer();
            timer.schedule(new TimerTask() {
                @Override
                public void run() {
                    WeatherFetcher.updateWeather(tempLbl, condLbl);
                }
            }, 600000, 600000);

            // =============== CONVERTER LOGIC ===============
            convertBtn.addActionListener(e -> {
                String input = inputField.getText().trim();
                if (input.isEmpty()) {
                    resultLabel.setText("Please enter a value");
                    resultLabel.setForeground(Color.RED);
                    return;
                }
                double value;
                try {
                    value = Double.parseDouble(input);
                } catch (NumberFormatException ex) {
                    resultLabel.setText("Invalid number!");
                    resultLabel.setForeground(Color.RED);
                    return;
                }

                String from = (String) fromBox.getSelectedItem();
                String to = (String) toBox.getSelectedItem();
                double result = convert(value, from, to);

                resultLabel.setText(String.format("%.2f %s", result, to));
                resultLabel.setForeground(new Color(0, 70, 140));
            });

            frame.setVisible(true);
        });
    }

    private static double convert(double value, String from, String to) {
        double c = switch (from) {
            case "Celsius" -> value;
            case "Fahrenheit" -> (value - 32) * 5.0 / 9.0;
            case "Kelvin" -> value - 273.15;
            default -> value;
        };
        return switch (to) {
            case "Celsius" -> c;
            case "Fahrenheit" -> c * 9.0 / 5.0 + 32;
            case "Kelvin" -> c + 273.15;
            default -> c;
        };
    }
}