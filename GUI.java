import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class GUI implements java.awt.event.ActionListener {
    
    private int count = 0;
    private JLabel label;
    private JFrame frame;
    private JPanel panel;
    
    public GUI() {
        // Constructor
        frame = new JFrame("Workout Application");
        JButton button = new JButton("Click Me");
        button.addActionListener(this);
        label = new JLabel("Number of clicks: 0");


        panel = new JPanel();
        panel.setBorder(javax.swing.BorderFactory.createTitledBorder("Workout Panel"));
        panel.setLayout(new java.awt.GridLayout(3, 1));
        panel.add(label);
        panel.add(button);

        frame.add(panel, java.awt.BorderLayout.CENTER);
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setTitle("Workout GUI");


    }
    
    public static void main(String[] args) {
        new GUI();
    }

    public void actionPerformed(java.awt.event.ActionEvent e) {
        // Handle button click event
        count++;
        label.setText("Number of clicks: " + count);
    }
    
}
