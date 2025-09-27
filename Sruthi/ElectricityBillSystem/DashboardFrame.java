import javax.swing.*;

public class DashboardFrame extends JFrame {
    public DashboardFrame() {
        setTitle("Dashboard - Electricity Bill System");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JMenuBar menuBar = new JMenuBar();

        JMenu customerMenu = new JMenu("Customers");
        JMenuItem addCustomer = new JMenuItem("Add/View Customers");

        JMenu billMenu = new JMenu("Bills");
        JMenuItem calcBill = new JMenuItem("Calculate Bill");
        JMenuItem reports = new JMenuItem("Reports");

        JMenu systemMenu = new JMenu("System");
        JMenuItem logout = new JMenuItem("Logout");
        JMenuItem exit = new JMenuItem("Exit");

        customerMenu.add(addCustomer);
        billMenu.add(calcBill);
        billMenu.add(reports);
        systemMenu.add(logout);
        systemMenu.add(exit);

        menuBar.add(customerMenu);
        menuBar.add(billMenu);
        menuBar.add(systemMenu);
        setJMenuBar(menuBar);

        addCustomer.addActionListener(e -> new CustomerFrame().setVisible(true));
        calcBill.addActionListener(e -> new BillCalculatorFrame().setVisible(true));
        reports.addActionListener(e -> new ReportFrame().setVisible(true));
        logout.addActionListener(e -> { new LoginFrame().setVisible(true); dispose(); });
        exit.addActionListener(e -> System.exit(0));
    }
}
