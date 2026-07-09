import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class Calculator extends JFrame implements ActionListener{

  JLabel l1,l2,l3;
  JTextField tf1,tf2;
  JButton b1,b2,b3,b4;

 Calculator()
 {
  setTitle("Calculator V1.0");
 
  setLayout(new FlowLayout());

  l1 = new JLabel("Enter First number ");
  add(l1);
  tf1 = new JTextField(20);
  add(tf1);
  
  l2 = new JLabel("Enter Second number ");
  add(l2);
  tf2 = new JTextField(20);
  add(tf2);
  l3 = new JLabel("Result =");
  add(l3);

  b1 = new JButton("+");
  add(b1);

  b2 = new JButton("-");
  add(b2);

  b3 = new JButton("*");
  add(b3);

  b4 = new JButton("/");
  add(b4);
  
  b1.addActionListener(this);
  b2.addActionListener(this);
  b3.addActionListener(this);
  b4.addActionListener(this);

 }

 public void actionPerformed(ActionEvent e) {
   int f = Integer.parseInt(tf1.getText());
   int s = Integer.parseInt(tf2.getText()); 
   int c=0;

   if(e.getSource() == b1)
   {
     c = f+s;
   }
   else if(e.getSource() == b2)
   {
     c = f-s;
   }
   else if(e.getSource() == b3)
   {
     c = f*s;
   }
   else if(e.getSource() == b4)
   {
    c = f/s;
   }

   l3.setText("Result="+ c);

 }

 public static void main(String[] args) {
     Calculator c = new Calculator();
     c.setSize(800,800);
     c.setVisible(true);
     
 }
}
