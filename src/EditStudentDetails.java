import java.awt.*;
import java.sql.*;
import javax.swing.*;

public class EditStudentDetails extends JFrame {
    public EditStudentDetails() {
        setTitle("Edit Student Details");
        setSize(400, 400);
        setLayout(new GridLayout(6,2,10,10));

        JLabel idLabel = new JLabel("Student ID:");
        JTextField idField = new JTextField();
        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();
        JLabel emailLabel = new JLabel("Email:");
        JTextField emailField = new JTextField();
        JLabel rollLabel = new JLabel("Roll No:");
        JTextField rollField = new JTextField();
        JLabel phoneLabel = new JLabel("Phone:");
        JTextField phoneField = new JTextField();
        JButton updateBtn = new JButton("Update");

        add(idLabel); add(idField);
        add(nameLabel); add(nameField);
        add(emailLabel); add(emailField);
        add(rollLabel); add(rollField);
        add(phoneLabel); add(phoneField);
        add(new JLabel()); add(updateBtn);

        updateBtn.addActionListener(e -> {
            int id = Integer.parseInt(idField.getText());
            String name = nameField.getText();
            String email = emailField.getText();
            String roll = rollField.getText();
            String phone = phoneField.getText();

            try {
                Connection con = Database.getConnection();
                PreparedStatement ps = con.prepareStatement(
                    "UPDATE student SET name=?, email=?, roll_no=?, phone=? WHERE id=?"
                );
                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, roll);
                ps.setString(4, phone);
                ps.setInt(5, id);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(null, "Student Updated Successfully!");
            } catch(SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error: "+ex.getMessage());
            }
        });

        setVisible(true);
    }
}
