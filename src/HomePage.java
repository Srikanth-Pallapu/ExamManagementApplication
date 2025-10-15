import java.awt.*;
import javax.swing.*;

public class HomePage extends JFrame {
    public HomePage() {
        setTitle("Exam Management System");
        setSize(400, 300);
        setLayout(new GridLayout(4, 1, 10, 10));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JButton adminSignUpBtn = new JButton("Admin Sign Up");
        JButton adminLoginBtn = new JButton("Admin Login");
        JButton studentSignUpBtn = new JButton("Student Sign Up");
        JButton studentLoginBtn = new JButton("Student Login");

        add(adminSignUpBtn);
        add(adminLoginBtn);
        add(studentSignUpBtn);
        add(studentLoginBtn);

        adminSignUpBtn.addActionListener(e -> new AdminSignup());
        adminLoginBtn.addActionListener(e -> new AdminLogin());
        studentSignUpBtn.addActionListener(e -> new StudentSignup());
        studentLoginBtn.addActionListener(e -> new StudentLogin());

        setVisible(true);
    }
}
