import javax.swing.*;
import java.awt.event.*;
public class swingclick implements ActionListener
{
    
    JFrame frame;
    JLabel label;
    JButton button;
    swingclick()
    {
        frame= new JFrame();
        label=new JLabel("This is new label");
        button=new JButton("Click");
        button.setBounds(111,111,111,111);
        label.setBounds(200,200,220,220);
        frame.add(button);
        frame.add(label);
        frame.setSize(500,500);
        frame.setVisible(true);
        button.addActionListener(this);
    }
    public void actionPerformed(ActionEvent e)
    {
        String val=label.getText();
        label.setText(val +"demo");
    }
    public static void main(String[] args)
    {
        new swingclick();
    }
}