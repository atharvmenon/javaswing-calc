import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener {
    private JTextField display;
    private double num1 = 0, num2 = 0, result = 0;
    private char operator;

    public Calculator() {
        // Frame setup
        setTitle("Calculator");
        setSize(350, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(245, 245, 245));

        // Display field
        display = new JTextField();
        display.setFont(new Font("Segoe UI", Font.BOLD, 28));
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setBackground(Color.WHITE);
        display.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        add(display, BorderLayout.NORTH);

        // Panel for buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 4, 10, 10));
        buttonPanel.setBackground(new Color(230, 230, 230));
        add(buttonPanel, BorderLayout.CENTER);

        // Buttons
        String[] buttons = {
            "C", "←", "%", "/",
            "7", "8", "9", "*",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "0", ".", "=", 
        };

        for (String text : buttons) {
            JButton button = new JButton(text);
            button.setFont(new Font("Segoe UI", Font.BOLD, 20));
            button.setFocusPainted(false);
            button.setBackground(Color.WHITE);
            button.setForeground(Color.DARK_GRAY);
            button.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
            button.addActionListener(this);

            // Highlight operation buttons
            if ("/*-+%".contains(text)) {
                button.setBackground(new Color(173, 216, 230));
            } else if (text.equals("=")) {
                button.setBackground(new Color(138, 180, 248));
                button.setForeground(Color.WHITE);
            } else if (text.equals("C")) {
                button.setBackground(new Color(255, 160, 122));
                button.setForeground(Color.WHITE);
            }

            // Hover effect
            button.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    button.setBackground(button.getBackground().darker());
                }

                public void mouseExited(java.awt.event.MouseEvent evt) {
                    if ("/*-+%".contains(text))
                        button.setBackground(new Color(173, 216, 230));
                    else if (text.equals("="))
                        button.setBackground(new Color(138, 180, 248));
                    else if (text.equals("C"))
                        button.setBackground(new Color(255, 160, 122));
                    else
                        button.setBackground(Color.WHITE);
                }
            });

            buttonPanel.add(button);
        }

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String input = e.getActionCommand();

        if ((input.charAt(0) >= '0' && input.charAt(0) <= '9') || input.equals(".")) {
            display.setText(display.getText() + input);
        } else if (input.equals("C")) {
            display.setText("");
            num1 = num2 = result = 0;
        } else if (input.equals("←")) {
            String s = display.getText();
            if (!s.isEmpty()) {
                display.setText(s.substring(0, s.length() - 1));
            }
        } else if (input.equals("=")) {
            try {
                num2 = Double.parseDouble(display.getText());
                switch (operator) {
                    case '+': result = num1 + num2; break;
                    case '-': result = num1 - num2; break;
                    case '*': result = num1 * num2; break;
                    case '/': result = num2 == 0 ? 0 : num1 / num2; break;
                    case '%': result = num1 % num2; break;
                }
                display.setText(String.valueOf(result));
                num1 = result;
            } catch (Exception ex) {
                display.setText("Error");
            }
        } else {
            try {
                num1 = Double.parseDouble(display.getText());
                operator = input.charAt(0);
                display.setText("");
            } catch (Exception ex) {
                display.setText("");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Calculator());
    }
}
