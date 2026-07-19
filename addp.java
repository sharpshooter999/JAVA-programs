import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class addp
{
    public static void main(String[] args)
    {
        JFrame frame=new JFrame("ADD TWO NUMBERS");
        frame.setSize(400,200);
        frame.setLayout(new GridLayout(3,2));
        
        JLabel label1=new JLabel("First Number:");
        JLabel label2=new JLabel("Second number:");
        JTextField textField1=new JTextField();
        JTextField textField2=new JTextField();
        JButton addButton=new JButton("ADD");
        JLabel resultLabel=new JLabel();
        frame.add(label1);
        frame.add(textField1);
        frame.add(label2);
        frame.add(textField2);
        frame.add(addButton);
        frame.add(resultLabel);
        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e)
            {
                try{
                    int num1=Integer.parseInt(textField1.getText());
                    int num2=Integer.parseInt(textField2.getText());
                    int sum=num1+num2;
                    resultLabel.setText("Result"+sum);
                }
                catch(NumberFormatException ex){
                    JOptionPane.showMessageDialog(frame,"Please enter valid numbers ","Error",JOptionPane.ERROR_MESSAGE);

                }
            }
            
        });
        frame.setVisible(true);
        
    }
}