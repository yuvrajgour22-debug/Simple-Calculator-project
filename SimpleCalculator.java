import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SimpleCalculator extends JFrame implements ActionListener {

    JTextField t1, t2, result;
    JButton add, sub, mul, div;

    SimpleCalculator() {
        setTitle("Simple Calculator");
        setSize(350, 250);
        setLayout(new GridLayout(5, 2, 10, 10));

        t1 = new JTextField();
        t2 = new JTextField();
        result = new JTextField();
        result.setEditable(false);

        add(new JLabel("Enter First Number:"));
        add(t1);

        add(new JLabel("Enter Second Number:"));
        add(t2);

        add(new JLabel("Result:"));
        add(result);

        add = new JButton("Add");
        sub = new JButton("Subtract");
        mul = new JButton("Multiply");
        div = new JButton("Divide");

        add.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        div.addActionListener(this);

        add(add);
        add(sub);
        add(mul);
        add(div);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        double a = Double.parseDouble(t1.getText());
        double b = Double.parseDouble(t2.getText());

        if (e.getSource() == add) {
            result.setText(String.valueOf(a + b));
        }
        else if (e.getSource() == sub) {
            result.setText(String.valueOf(a - b));
        }
        else if (e.getSource() == mul) {
            result.setText(String.valueOf(a * b));
        }
        else if (e.getSource() == div) {
            if (b != 0) {
                result.setText(String.valueOf(a / b));
            } else {
                result.setText("Cannot divide by zero");
            }
        }
    }

    public static void main(String[] args) {
        new SimpleCalculator();
    }
}
