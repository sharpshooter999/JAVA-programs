import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SwapNumbers {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Swap Two Numbers");
        // frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);
        frame.setLayout(new GridLayout(4, 2));
        JLabel label1 = new JLabel("First Number: ");
        JLabel label2 = new JLabel("Second Number: ");
        JTextField textField1 = new JTextField();
        JTextField textField2 = new JTextField();
        JButton swapButton = new JButton("Swap");
        JLabel resultLabel1 = new JLabel();
        JLabel resultLabel2 = new JLabel();
        frame.add(label1);
        frame.add(textField1);
        frame.add(label2);
        frame.add(textField2);
        frame.add(swapButton);
        frame.add(new JLabel(""));
        frame.add(resultLabel1);
        frame.add(resultLabel2);
        swapButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int num1 = Integer.parseInt(textField1.getText());
                    int num2 = Integer.parseInt(textField2.getText());
                    int temp = num1;
                    num1 = num2;
                    num2 = temp;
                    resultLabel1.setText("First Number after swap: " + num1);
                    resultLabel2.setText("Second Number after swap: " + num2);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter valid numbers.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        frame.setVisible(true);
    }
}