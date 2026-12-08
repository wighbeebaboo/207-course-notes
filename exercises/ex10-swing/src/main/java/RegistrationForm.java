import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/**
 * A registration form with name fields and buttons.
 */
public class RegistrationForm {

    /**
     * Builds the form panel.
     *
     * @return the form's root panel
     */
    public static JPanel buildForm() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel fields = new JPanel(new GridLayout(2, 2, 5, 5));
        fields.add(new JLabel("First name:"));
        fields.add(new JTextField(12));
        fields.add(new JLabel("Last name:"));
        fields.add(new JTextField(12));

        JPanel buttons = new JPanel(new FlowLayout());
        buttons.add(new JButton("Submit"));
        buttons.add(new JButton("Cancel"));

        panel.add(fields, BorderLayout.CENTER);
        panel.add(buttons, BorderLayout.SOUTH);

        return panel;
    }

    /** Shows the form in a window. */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Registration");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(buildForm());
            frame.pack();
            frame.setVisible(true);
        });
    }
}