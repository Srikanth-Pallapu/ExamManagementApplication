import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class StudentLogin extends JFrame {
    public StudentLogin() {
        setTitle("Student Login");
        setSize(400, 200);
        setLayout(new GridLayout(3,2,10,10));

        JLabel rollLabel = new JLabel("Roll Number:");
        JTextField rollField = new JTextField();
        JLabel passLabel = new JLabel("Password:");
        JPasswordField passField = new JPasswordField();
        JButton loginBtn = new JButton("Login");
        JButton backBtn = new JButton("Back");

        add(rollLabel); add(rollField);
        add(passLabel); add(passField);
        add(loginBtn); add(backBtn);

        loginBtn.addActionListener(e -> {
            String roll = rollField.getText();
            String pass = new String(passField.getPassword());

            try {
                Connection con = Database.getConnection();
                PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM student WHERE roll_no=? AND password=?"
                );
                ps.setString(1, roll);
                ps.setString(2, pass);
                ResultSet rs = ps.executeQuery();

                if(rs.next()) {
                    int studentId = rs.getInt("id");
                    JOptionPane.showMessageDialog(null, "Login Successful!");
                    dispose();
                    new StudentDashboard(studentId);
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
   