import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class StudentSignup extends JFrame {
    public StudentSignup() {
        setTitle("Student Sign Up");
        setSize(400, 400);
        setLayout(new GridLayout(6,2,10,10));

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();
        JLabel emailLabel = new JLabel("Email:");
        JTextField emailField = new JTextField();
        JLabel rollLabel = new JLabel("Roll No:");
        JTextField rollField = new JTextField();
        JLabel phoneLabel = new JLabel("Phone:");
        JTextField phoneField = new JTextField();
        JLabel passLabel = new JLabel("Password:");
        JPasswordField passField = new JPasswordField();
        JButton signUpBtn = new JButton("Sign Up");
        JButton backBtn = new JButton("Back");

        add(nameLabel); add(nameField);
        add(emailLabel); add(emailField);
        add(rollLabel); add(rollField);
        add(phoneLabel); add(phoneField);
        add(passLabel); add(passField);
        add(signUpBtn); add(backBtn);

        signUpBtn.addActionListener(e -> {
            String name = nameField.getText();
            String email = emailField.getText();
            String roll = rollField.getText();
            String phone = phoneField.getText();
            String pass = new String(passField.getPassword());

            try {
                Connection con = Database.getConnection();
                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO student(name,email,roll_no,phone,password) VALUES(?,?,?,?,?)"
                );
                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, roll);
                ps.setString(4, phone);
                ps.setString(5, pass);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(null, "Student Registered Successfully!");
                dispose();
            } catch(SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null,"Error: "+ex.getMessage());
            }
        });

        backBtn.addActionListener(e -> {
            dispose();
            new HomePage();
        });

        setVisible(true);
    }
}
