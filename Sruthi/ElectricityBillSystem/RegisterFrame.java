import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class RegisterFrame extends JFrame {
    JTextField userField;
    JPasswordField passField;
    JButton registerBtn, backBtn;

    public RegisterFrame() {
        setTitle("Register - Electricity Bill System");
        setSize(350, 200);
        setLayout(new GridLayout(3, 2));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        add(new JLabel("Username:"));
        userField = new JTextField();
        add(userField);

        add(new JLabel("Password:"));
        passField = new JPasswordField();
        add(passField);

        registerBtn = new JButton("Register");
        backBtn = new JButton("Back to Login");
        add(registerBtn);
        add(backBtn);

        registerBtn.addActionListener(e -> register());
        backBtn.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
    }

    private void register() {
        try (Connection con = DBConnection.getConnection()) {
            String u = userField.getText();
            String p = new String(passField.getPassword());

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO users(username, password, role) VALUES(?,?,?)"
            );
            ps.setString(1, u);
            ps.setString(2, p);
            ps.setString(3, "user");
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Registration Successful!");
            new LoginFrame().setVisible(true);
            dispose();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
