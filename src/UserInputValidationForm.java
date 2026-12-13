
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class UserInputValidationForm extends JFrame {

    private JLabel usrInput;
    private JTextField txtField;
    private JButton testButton;
    private JLabel rspLabel;
    private JPanel panelMain;

    private JLabel ageLabel;
    private JTextField ageField;

    public UserInputValidationForm() {

        setTitle("My User Input Validation GUI");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Create GUI components
        usrInput = new JLabel("Enter Username (5-20 characters):");
        txtField = new JTextField(15);

        ageLabel = new JLabel("Enter Age (16-100):");
        ageField = new JTextField(15);

        testButton = new JButton("Validate");
        rspLabel = new JLabel("Response: Enter your information");

        panelMain = new JPanel();
        panelMain.setLayout(new BoxLayout(panelMain, BoxLayout.Y_AXIS));

        panelMain.add(usrInput);
        panelMain.add(txtField);
        panelMain.add(ageLabel);
        panelMain.add(ageField);
        panelMain.add(testButton);
        panelMain.add(rspLabel);

        setContentPane(panelMain);

        // Validate username and age
        testButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String username = txtField.getText();
                String ageText = ageField.getText();

                // Username validation
                if (username == null || username.trim().isEmpty()) {
                    rspLabel.setText("Error: Username cannot be empty or spaces only.");
                    return;
                }

                if (username.length() < 5 || username.length() > 20) {
                    rspLabel.setText("Error: Username must be 5-20 characters.");
                    return;
                }

                // Age validation
                int age;

                try {
                    age = Integer.parseInt(ageText.trim());
                } catch (NumberFormatException ex) {
                    rspLabel.setText("Error: Age must be a whole number.");
                    return;
                }

                if (age < 16 || age > 100) {
                    rspLabel.setText("Error: Age must be between 16 and 100.");
                    return;
                }

                // Both inputs are valid
                rspLabel.setText("Success! Username and age are valid.");
            }
        });

        setSize(400, 250);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new UserInputValidationForm();
    }
}
