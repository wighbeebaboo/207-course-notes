import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/**
 * A panel that counts button clicks.
 */
public class CounterPanel extends JPanel {

    private int count = 0;
    private final JButton button = new JButton("Click me");
    private final JLabel label = new JLabel("Count: 0");

    /** Builds the panel and wires up the button. */
    public CounterPanel() {
        add(label);
        add(button);

        button.addActionListener(e -> {
            count++;
            label.setText("Count: " + count);
        });
    }

    /**
     * Returns the button.
     *
     * @return the button
     */
    public JButton getButton() {
        return button;
    }

    /**
     * Returns the label that displays the count.
     *
     * @return the label
     */
    public JLabel getLabel() {
        return label;
    }

    /** Shows the panel in a window. */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Counter");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new CounterPanel());
            frame.pack();
            frame.setVisible(true);
        });
    }
}