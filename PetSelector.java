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
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());

        // Panel for radio buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5, 1));

        // Create radio buttons
        JRadioButton bird = new JRadioButton("Bird");
        JRadioButton cat = new JRadioButton("Cat");
        JRadioButton dog = new JRadioButton("Dog");
        JRadioButton rabbit = new JRadioButton("Rabbit");
        JRadioButton pig = new JRadioButton("Pig");

        // Group radio buttons
        ButtonGroup group = new ButtonGroup();
        group.add(bird);
        group.add(cat);
        group.add(dog);
        group.add(rabbit);
        group.add(pig);

        // Set action commands
        bird.setActionCommand("bird");
        cat.setActionCommand("cat");
        dog.setActionCommand("dog");
        rabbit.setActionCommand("rabbit");
        pig.setActionCommand("pig");

        // Add action listeners
        bird.addActionListener(this);
        cat.addActionListener(this);
        dog.addActionListener(this);
        rabbit.addActionListener(this);
        pig.addActionListener(this);

        // Add buttons to panel
        buttonPanel.add(bird);
        buttonPanel.add(cat);
        buttonPanel.add(dog);
        buttonPanel.add(rabbit);
        buttonPanel.add(pig);

        // Image label
        imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(JLabel.CENTER);

        // Add components to frame
        this.add(buttonPanel, BorderLayout.WEST);
        this.add(imageLabel, BorderLayout.CENTER);

        // Default selection
        bird.setSelected(true);
        this.updatePet("bird");

        this.setLocationRelativeTo((Component)null);
        this.setVisible(true);
    }

    // Resize image
    public ImageIcon resizeImage(String path) {
        ImageIcon icon = new ImageIcon(path);
        Image img = icon.getImage();
        Image resized = img.getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        return new ImageIcon(resized);
    }

    // Update pet image + message
    public void updatePet(String pet) {
        this.imageLabel.setIcon(this.resizeImage(pet + ".png"));
        String displayName = pet.substring(0, 1).toUpperCase() + pet.substring(1);
        JOptionPane.showMessageDialog(this, "You selected: " + displayName);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String pet = e.getActionCommand();
        this.updatePet(pet);
    }

    public static void main(String[] args) {
        new PetSelector();
    }
}