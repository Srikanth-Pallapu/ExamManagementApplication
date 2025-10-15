import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class ViewResults extends JFrame {
    public ViewResults(int studentId) {
        setTitle("View Results");
        setSize(400, 400);
        setLayout(new GridLayout(0,1,5,5));

        try {
            Connection con = Database.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "SELECT exam.question, results.selected_option, exam.correct_option, results.marks " +
                "FROM results INNER JOIN exam ON results.exam_id=exam.id " +
                "WHERE results.student_id=?"
            );
            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();

            int totalMarks = 0;
            while(rs.next()) {
                add(new JLabel("Q: " + rs.getString("question")));
                add(new JLabel("Your Answer: " + rs.getString("selected_option")));
                add(new JLabel("Correct Answer: " + rs.getString("correct_option")));
                add(new JLabel("Marks: " + rs.getInt("marks")));
                add(new JLabel("----------------------------"));
                totalMarks += rs.getInt("marks");
            }
            add(new JLabel("Total Marks: " + totalMarks));
        } catch(SQLException ex) {
            ex.printStackTrace();
        }

        setVisible(true);
    }
}
