import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class AdminLogin extends JFrame {
    public AdminLogin() {
        setTitle("Admin Login");
        setSize(400, 200);
        setLayout(new GridLayout(3,2,10,10));

        JLabel usernameLabel = new JLabel("Username:");
        JTextField usernameField = new JTextField();
        JLabel passLabel = new JLabel("Password:");
        JPasswordField passField = new JPasswordField();
        JButton loginBtn = new JButton("Login");
        JButton backBtn = new JButton("Back");

        add(usernameLabel); add(usernameField);
        add(passLabel); add(passField);
        add(loginBtn); add(backBtn);

        loginBtn.addActionListener(e -> {
            String username = usernameField.getText();
            String pass = new String(passField.getPassword());

            try {
                Connection con = Database.getConnection();
                PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM admin WHERE username=? AND password=?"
                );
                ps.setString(1, username);
                ps.setString(2, pass);
                ResultSet rs = ps.executeQuery();

                if(rs.next()) {
                    JOptionPane.showMessageDialog(null, "Login Successful!");
                    dispose();
                    new AdminDashboard();
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Credentials!");
                }
            } catch(SQLException ex) {
                ex.printStackTrace();
            }
        });

        backBtn.addActionListener(e -> {
            dispose();
            new HomePage();
        });

        setVisible(true);
    }
}
