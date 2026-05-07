import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class LoginWindow {

   
    private JFrame frame;
    private JTextField usernameBox;
    private JPasswordField passwordBox;

    
    private String correctUsername = "medstudent";
    private String correctPassword = "study123";

    public LoginWindow() {

       
        frame = new JFrame("Med Study Assistant - Login");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 15));
        frame.getContentPane().setBackground(new Color(230, 245, 255));

      
        JLabel titleLabel = new JLabel("Med Study Assistant");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(new Color(0, 102, 153));

       
        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        usernameBox = new JTextField(20);
        usernameBox.setFont(new Font("Arial", Font.PLAIN, 14));

        
        JLabel passLabel = new JLabel("Password: ");
        passLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        passwordBox = new JPasswordField(20);
        passwordBox.setFont(new Font("Arial", Font.PLAIN, 14));

       
        JButton loginButton = new JButton("Login");
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        loginButton.setBackground(new Color(0, 153, 204));
        loginButton.setForeground(Color.WHITE);

       
        JLabel hintLabel = new JLabel("Username: medstudent  |  Password: study123");
        hintLabel.setFont(new Font("Arial", Font.ITALIC, 11));
        hintLabel.setForeground(Color.GRAY);

        
        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                checkLogin();
            }
        });

       
        frame.add(titleLabel);
        frame.add(userLabel);
        frame.add(usernameBox);
        frame.add(passLabel);
        frame.add(passwordBox);
        frame.add(loginButton);
        frame.add(hintLabel);

      
        frame.setLocationRelativeTo(null);
    }

    
    public void checkLogin() {

        String enteredUsername = usernameBox.getText();
        String enteredPassword = new String(passwordBox.getPassword());

        if (enteredUsername.equals(correctUsername) && enteredPassword.equals(correctPassword)) {

            
            frame.dispose();
            NotesWindow notesWindow = new NotesWindow();
            notesWindow.show();

        } else {

         
            JOptionPane.showMessageDialog(frame,
                    "Wrong username or password. Please try again.",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public void show() {
        frame.setVisible(true);
    }

}
