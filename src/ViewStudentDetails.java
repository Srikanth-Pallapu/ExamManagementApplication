import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class ViewStudentDetails extends JFrame {
    public ViewStudentDetails(int studentId) {
        setTitle("Student Profile");
        setSize(400,300);
        setLayout(new GridLayout(0,1,5,5));

        try {
            Connection con = Database.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM student WHERE id=?");
            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                add(new JLabel("Name: " + rs.getString("name")));
                add(new JLabel("Email: " + rs.getString("email")));
                add(new JLabel("Roll No: " + rs.getString("roll_no")));
                add(new JLabel("Phone: " + rs.getString("phone")));
            }
        } catch(SQLException ex) {
            ex.printStackTrace();
        }

        setVisible(true);
    }
}
