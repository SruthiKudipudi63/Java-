import javax.swing.*;
import java.sql.*;

public class ReportFrame extends JFrame {
    JTextArea reportArea;
    JButton exportBtn;

    public ReportFrame() {
        setTitle("Reports");
        setSize(500, 400);
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));
        setLocationRelativeTo(null);

        reportArea = new JTextArea(15, 40);
        exportBtn = new JButton("Export to File");

        add(new JScrollPane(reportArea));
        add(exportBtn);

        loadReports();

        exportBtn.addActionListener(e -> utils.ExportUtils.exportToFile(reportArea.getText()));
    }

    private void loadReports() {
        try (Connection con = DBConnection.getConnection()) {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(
                    "SELECT b.id, c.name, b.units, b.amount, b.bill_date " +
                    "FROM bills b JOIN customers c ON b.customer_id = c.id"
            );
            StringBuilder sb = new StringBuilder();

            while (rs.next()) {
                sb.append("BillID: ").append(rs.getInt("id"))
                        .append(", Customer: ").append(rs.getString("name"))
                        .append(", Units: ").append(rs.getInt("units"))
                        .append(", Amount: ").append(rs.getDouble("amount"))
                        .append(", Date: ").append(rs.getDate("bill_date"))
                        .append("\n");
            }
            reportArea.setText(sb.toString());
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
