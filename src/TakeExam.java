import java.awt.*;
import java.sql.*;
import java.util.ArrayList;
import javax.swing.*;

public class TakeExam extends JFrame {
    int studentId;
    ArrayList<Integer> questionIds = new ArrayList<>();
    ArrayList<JTextField> answerFields = new ArrayList<>();

    public TakeExam(int studentId) {
        this.studentId = studentId;
        setTitle("Take Exam");
        setSize(600, 600);
        setLayout(new GridLayout(0,1,5,5));

        try {
            Connection con = Database.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM exam");
            while(rs.next()) {
                int qId = rs.getInt("id");
                questionIds.add(qId);

                add(new JLabel("Q: " + rs.getString("question")));
                add(new JLabel("A: " + rs.getString("option_a")));
                add(new JLabel("B: " + rs.getString("option_b")));
                add(new JLabel("C: " + rs.getString("option_c")));
                add(new JLabel("D: " + rs.getString("option_d")));

                JTextField ansField = new JTextField();
                answerFields.add(ansField);
                add(new JLabel("Your Answer (A/B/C/D):"));
                add(ansField);
            }

            JButton submitBtn = new JButton("Submit Exam");
            add(submitBtn);

            submitBtn.addActionListener(e -> submitExam());
        } catch(SQLException ex) {
            ex.printStackTrace();
        }

        setVisible(true);
    }

    private void submitExam() {
        try {
            Connection con = Database.getConnection();
            int marks = 0;
            for(int i=0;i<questionIds.size();i++) {
                int qId = questionIds.get(i);
                String ans = answerFields.get(i).getText().toUpperCase();

                PreparedStatement ps1 = con.prepareStatement("SELECT correct_option FROM exam WHERE id=?");
                ps1.setInt(1,qId);
                ResultSet rs = ps1.executeQuery();
                String correct = "";
                if(rs.next()) correct = rs.getString("correct_option");

                int mark = ans.equals(correct)?1:0;
                marks += mark;

                PreparedStatement ps2 = con.prepareStatement(
                    "INSERT INTO results(student_id,exam_id,selected_option,marks) VALUES(?,?,?,?)"
                );
                ps2.setInt(1, studentId);
                ps2.setInt(2, qId);
                ps2.setString(3, ans);
                ps2.setInt(4, mark);
                ps2.executeUpdate();
            }

            JOptionPane.showMessageDialog(null, "Exam Submitted! Total Marks: " + marks);
            dispose();
        } catch(SQLException ex) {
            ex.printStackTrace();
        }
    }
}
