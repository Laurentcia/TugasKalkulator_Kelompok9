package Kalkulator;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.Border;

public class CalculatorSwing extends JFrame implements ActionListener {

    private JTextField display;
    private double num1 = 0, num2 = 0;
    private String operator = "";

    public CalculatorSwing() {

        setTitle("Kalkulator Kelompok 9");
        setSize(400, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        getContentPane().setBackground(new Color(20, 0, 10)); // hitam maroon gelap


        display = new JTextField();
        display.setBackground(new Color(20, 0, 10));
        display.setForeground(Color.WHITE);
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        display.setFont(new Font("Arial", Font.BOLD, 40));
        display.setEditable(false);
        display.setBorder(BorderFactory.createEmptyBorder(25, 20, 25, 20));
        add(display, BorderLayout.NORTH);

     
        JPanel panel = new JPanel(new GridLayout(5, 4, 10, 10));
        panel.setBackground(new Color(20, 0, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        String[] buttons = {
            "AC", "+/-", "%", "÷",
            "7", "8", "9", "×",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "0", ".", "⌫", "="
        };

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 26));
            btn.setFocusPainted(false);

            if (text.equals("AC") || text.equals("+/-") || text.equals("%") || text.equals("⌫")) {
                btn.setBackground(new Color(60, 0, 30)); // maroon muda
                btn.setForeground(Color.WHITE);
            } else if (text.equals("÷") || text.equals("×") || text.equals("-") || text.equals("+") || text.equals("=")) {
                btn.setBackground(new Color(140, 0, 40)); // maroon tua
                btn.setForeground(Color.WHITE);
            } else {
                btn.setBackground(new Color(100, 0, 30)); // angka maroon medium
                btn.setForeground(Color.WHITE);
            }

            btn.setBorder(new RoundedBorder(35)); // bulat
            btn.addActionListener(this);
            panel.add(btn);
        }

        add(panel, BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

       
        if (cmd.matches("[0-9]") || cmd.equals(".")) {
            display.setText(display.getText() + cmd);
            return;
        }

        
        if (cmd.equals("AC")) {
            display.setText("");
            num1 = num2 = 0;
            operator = "";
            return;
        }

     
        if (cmd.equals("⌫")) {
            String text = display.getText();
            if (!text.isEmpty()) {
                display.setText(text.substring(0, text.length() - 1));
            }
            return;
        }

        if (cmd.equals("+") || cmd.equals("-") ||
            cmd.equals("×") || cmd.equals("÷")) {

            if (!display.getText().isEmpty()) {
                num1 = Double.parseDouble(display.getText());
                operator = cmd;
                display.setText("");
            }
            return;
        }

    
        if (cmd.equals("=")) {

            if (display.getText().isEmpty()) return;

            num2 = Double.parseDouble(display.getText());
            double result = 0;

            switch (operator) {
                case "+": result = num1 + num2; break;
                case "-": result = num1 - num2; break;
                case "×": result = num1 * num2; break;
                case "÷":
                    if (num2 == 0) {
                        display.setText("Error");
                        return;
                    }
                    result = num1 / num2;
                    break;
            }

      
            display.setText((result % 1 == 0) ? String.valueOf((int) result) : String.valueOf(result));
        }
    }

    class RoundedBorder implements Border {
        private int radius;

        RoundedBorder(int radius) {
            this.radius = radius;
        }

        public Insets getBorderInsets(Component c) {
            return new Insets(10, 10, 10, 10);
        }

        public boolean isBorderOpaque() {
            return false;
        }

        public void paintBorder(Component c, Graphics g, int x, int y, int w, int h) {
            g.setColor(new Color(255, 230, 240)); // border tipis pink muda
            g.drawRoundRect(x, y, w - 1, h - 1, radius, radius);
        }
    }

    public static void main(String[] args) {
        new CalculatorSwing().setVisible(true);
    }
}
