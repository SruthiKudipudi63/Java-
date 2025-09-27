import javax.swing.*;
import java.sql.*;
import java.time.LocalDate;

public class BillCalculatorFrame extends JFrame {
    JTextField custIdField, unitsField;
    JButton calcBtn, saveBtn;
    JTextArea resultArea;

    public BillCalculatorFrame() {
        setTitle("Bill Calculator");
        setSize(400, 300);
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));
        setLocationRelativeTo(null);

        // Labels + empty text fields
        add(new JLabel("Customer ID:"));
        custIdField = new JTextField(15);
        add(custIdField);

        add(new JLabel("Units Consumed:"));
        unitsField = new JTextField(15);
        add(unitsField);

        calcBtn = new JButton("Calculate");
        saveBtn = new JButton("Save Bill");
        resultArea = new JTextArea(5, 30);

        add(calcBtn);
        add(saveBtn);
        add(new JScrollPane(resultArea));

        calcBtn.addActionListener(e -> calculate());
        saveBtn.addActionListener(e -> saveBill());
    }

    private void calculate() {
        try {
            int units = Integer.parseInt(unitsField.getText().trim());
            double amount = utils.BillCalculator.calculateBill(units);
            resultArea.setText("Units: " + units + "\nAmount: " + amount);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number for units.");
        }
    }

    private void saveBill() {
        try (Connection con = DBConnection.getConnection()) {
            int custId = Integer.parseInt(custIdField.getText().trim());
            int units = Integer.parseInt(unitsField.getText().trim());
            double amount = utils.BillCalculator.calculateBill(units);

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO bills(customer_id, units, amount, bill_date) VALUES (?,?,?,?)"
            );
            ps.setInt(1, custId);
            ps.setInt(2, units);
            ps.setDouble(3, amount);
            ps.setDate(4, java.sql.Date.valueOf(LocalDate.now()));
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Bill Saved!");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter valid numbers for Customer ID and Units.");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
