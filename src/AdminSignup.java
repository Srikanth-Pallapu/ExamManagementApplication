import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class AdminSignup extends JFrame {
    public AdminSignup() {
        setTitle("Admin Sign Up");
        setSize(400, 300);
        setLayout(new GridLayout(4, 2, 10, 10));

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();
        JLabel usernameLabel = new JLabel("Username:");
        JTextField usernameField = new JTextField();
        JLabel passLabel = new JLabel("Password:");
        JPasswordField passField = new JPasswordField();
        JButton signUpBtn = new JButton("Sign Up");
        JButton backBtn = new JButton("Back");

        add(nameLabel); add(nameField);
        add(usernameLabel); add(usernameField);
        add(passLabel); add(passField);
        add(signUpBtn); add(backBtn);

        signUpBtn.addActionListener(e -> {
            String name = nameField.getText();
            String username = usernameField.getText();
            String pass = new String(passField.getPassword());

            try {
                Connection con = Database.getConnection();
                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO admin(name, username, password) VALUES(?,?,?)"
                );
                ps.setString(1, name);
                ps.setString(2, username);
                ps.setString(3, pass);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(null, "Admin Registered Successfully!");
                dispose();
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            }
        });

        backBtn.addActionListener(e -> {
            dispose();
            new HomePage();
        });

        setVisible(true);
    }
}
