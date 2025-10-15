import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class ConductExam extends JFrame {
    public ConductExam() {
        setTitle("Add Exam Question");
        setSize(500, 400);
        setLayout(new GridLayout(7,2,10,10));

        JLabel questionLabel = new JLabel("Question:");
        JTextField questionField = new JTextField();
        JLabel aLabel = new JLabel("Option A:");
        JTextField aField = new JTextField();
        JLabel bLabel = new JLabel("Option B:");
        JTextField bField = new JTextField();
        JLabel cLabel = new JLabel("Option C:");
        JTextField cField = new JTextField();
        JLabel dLabel = new JLabel("Option D:");
        JTextField dField = new JTextField();
        JLabel correctLabel = new JLabel("Correct Option (A/B/C/D):");
        JTextField correctField = new JTextField();
        JButton addBtn = new JButton("Add Question");

        add(questionLabel); add(questionField);
        add(aLabel); add(aField);
        add(bLabel); add(bField);
        add(cLabel); add(cField);
        add(dLabel); add(dField);
        add(correctLabel); add(correctField);
        add(new JLabel()); add(addBtn);

        addBtn.addActionListener(e -> {
            String q = questionField.getText();
            String a = aField.getText();
            String b = bField.getText();
            String c = cField.getText();
            String d = dField.getText();
            String correct = correctField.getText().toUpperCase();

            try {
                Connection con = Database.getConnection();
                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO exam(question,option_a,option_b,option_c,option_d,correct_option) VALUES(?,?,?,?,?,?)"
                );
                ps.setString(1, q);
                ps.setString(2, a);
                ps.setString(3, b);
                ps.setString(4, c);
                ps.setString(5, d);
                ps.setString(6, correct);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(null, "Question Added Successfully!");
            } catch(SQLException ex) {
                ex.printStackTrace();
            }
        });

        setVisible(true);
    }
}
