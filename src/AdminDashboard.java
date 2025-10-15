import java.awt.*;
import javax.swing.*;

public class AdminDashboard extends JFrame {
    public AdminDashboard() {
        setTitle("Admin Dashboard");
        setSize(400, 300);
        setLayout(new GridLayout(3,1,10,10));

        JButton editStudentBtn = new JButton("Edit Student Details");
        JButton conductExamBtn = new JButton("Conduct Exam");
        JButton viewResultsBtn = new JButton("Submit / View Results");

        add(editStudentBtn);
        add(conductExamBtn);
        add(viewResultsBtn);

        editStudentBtn.addActionListener(e -> new EditStudentDetails());
        conductExamBtn.addActionListener(e -> new ConductExam());
        viewResultsBtn.addActionListener(e -> JOptionPane.showMessageDialog(null,"Feature will open Results module"));

        setVisible(true);
    }
}
