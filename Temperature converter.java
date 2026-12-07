package jagadeesh2117250020151;
import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;
public class TemperatureConverter extends JFrame {
    JTextField input = new JTextField(15);
    JLabel result = new JLabel("Result: ");
    DecimalFormat df = new DecimalFormat("0.0#");
    TemperatureConverter() {
        setTitle("Temperature Converter");
        setLayout(new FlowLayout());
        add(new JLabel("Enter Temperature:"));
        add(input);
        JButton c = new JButton("C to F");
        JButton f = new JButton("F to C");
        JButton clear = new JButton("Clear");
        add(c);
        add(f);
        add(clear);
        add(result);
        c.addActionListener(e -> convert(true));
        f.addActionListener(e -> convert(false));
        clear.addActionListener(e -> {
            input.setText("");
            result.setText("");
        });
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    void convert(boolean toF) {
        String s = input.getText().trim();
        if (s.isEmpty()) {
            result.setText("Please enter a temperature value.");
            return;
        }
        try {
            double t = Double.parseDouble(s);
            if (!Double.isFinite(t)) throw new NumberFormatException();
            double ans = toF ? t * 9 / 5 + 32 : (t - 32) * 5 / 9;
            result.setText("Result: " + df.format(ans) +
                (toF ? " °F" : " °C"));
        } catch (NumberFormatException e) {
            result.setText("Invalid input! Please enter a numeric value.");
        }
    }
    public static void main(String[] args) {
        new TemperatureConverter();
    }
}
