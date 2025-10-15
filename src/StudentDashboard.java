import javax.swing.*;
import java.awt.*;

public class StudentDashboard extends JFrame {
    int studentId;
    public StudentDashboard(int studentId) {
        this.studentId = studentId;

        setTitle("Student Dashboard");
        setSize(400, 300);
        setLayout(new GridLayout(3,1,10,10));

        JButton takeExamBtn = new JButton("Take Exam");
        JButton viewResultsBtn = new JButton("View Results");
        JButton viewDetailsBtn = new JButton("View Profile");

        add(takeExamBtn);
        add(viewResultsBtn);
        add(viewDetailsBtn);

        takeExamBtn.addActionListener(e -> new TakeExam(studentId));
        viewResultsBtn.addActionListener(e -> new ViewResults(studentId));
        viewDetailsBtn.addActionListener(e -> new ViewStudentDetails(studentId));

        setVisible(true);
    }
}
