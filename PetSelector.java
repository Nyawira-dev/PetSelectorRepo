// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

public class PetSelector extends JFrame implements ActionListener {
   JLabel imageLabel;

   public PetSelector() {
      this.setTitle("Radio Button Pet Selector");
      this.setSize(600, 450);
      this.setDefaultCloseOperation(3);
      this.setLayout(new BorderLayout());
      JPanel var1 = new JPanel();
      var1.setLayout(new GridLayout(5, 1));
      JRadioButton var2 = new JRadioButton("Bird");
      JRadioButton var3 = new JRadioButton("Cat");
      JRadioButton var4 = new JRadioButton("Dog");
      JRadioButton var5 = new JRadioButton("Rabbit");
      JRadioButton var6 = new JRadioButton("Pig");
      ButtonGroup var7 = new ButtonGroup();
      var7.add(var2);
      var7.add(var3);
      var7.add(var4);
      var7.add(var5);
      var7.add(var6);
      var2.setActionCommand("bird");
      var3.setActionCommand("cat");
      var4.setActionCommand("dog");
      var5.setActionCommand("rabbit");
      var6.setActionCommand("pig");
      var2.addActionListener(this);
      var3.addActionListener(this);
      var4.addActionListener(this);
      var5.addActionListener(this);
      var6.addActionListener(this);
      var1.add(var2);
      var1.add(var3);
      var1.add(var4);
      var1.add(var5);
      var1.add(var6);
      this.imageLabel = new JLabel();
      this.imageLabel.setHorizontalAlignment(0);
      this.add(var1, "West");
      this.add(this.imageLabel, "Center");
      var2.setSelected(true);
      this.updatePet("bird");
      this.setLocationRelativeTo((Component)null);
      this.setVisible(true);
   }

   public ImageIcon resizeImage(String var1) {
      ImageIcon var2 = new ImageIcon(var1);
      System.out.println(var1 + " width = " + var2.getIconWidth());
      Image var3 = var2.getImage();
      Image var4 = var3.getScaledInstance(200, 200, 4);
      return new ImageIcon(var4);
   }

   public void updatePet(String var1) {
      this.imageLabel.setIcon(this.resizeImage(var1 + ".png"));
      String var10001 = var1.substring(0, 1).toUpperCase();
      JOptionPane.showMessageDialog(this, "You selected: " + var10001 + var1.substring(1));
   }

   public void actionPerformed(ActionEvent var1) {
      String var2 = var1.getActionCommand();
      this.updatePet(var2);
   }

   public static void main(String[] var0) {
      new PetSelector();
   }
}

