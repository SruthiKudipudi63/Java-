import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class CustomerFrame extends JFrame {
    JTextField nameField, addressField, contactField;
    JButton addBtn, viewBtn;
    JTextArea displayArea;

    public CustomerFrame() {
        setTitle("Customer Management");
        setSize(500, 400);
        setLayout(new FlowLayout());
        setLocationRelativeTo(null);

        add(new JLabel("Name:"));
        nameField = new JTextField(15);
        add(nameField);

        add(new JLabel("Address:"));
        addressField = new JTextField(15);
        add(addressField);

        add(new JLabel("Contact:"));
        contactField = new JTextField(15);
        add(contactField);

        addBtn = new JButton("Add Customer");
        viewBtn = new JButton("View Customers");
        displayArea = new JTextArea(10, 40);
        add(addBtn);
        add(viewBtn);
        add(new JScrollPane(displayArea));

        addBtn.addActionListener(e -> addCustomer());
        viewBtn.addActionListener(e -> viewCustomers());
    }

    private void addCustomer() {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO customers(name, address, contact) VALUES(?,?,?)"
            );
            ps.setString(1, nameField.getText());
            ps.setString(2, addressField.getText());
            ps.setString(3, contactField.getText());
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Customer Added!");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void viewCustomers() {
        try (Connection con = DBConnection.getConnection()) {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM customers");
            StringBuilder sb = new StringBuilder();

            while (rs.next()) {
                sb.append("ID: ").append(rs.getInt("id"))
                        .append(", Name: ").append(rs.getString("name"))
                        .append(", Address: ").append(rs.getString("address"))
                        .append(", Contact: ").append(rs.getString("contact"))
                        .append("\n");
            }
            displayArea.setText(sb.toString());
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
