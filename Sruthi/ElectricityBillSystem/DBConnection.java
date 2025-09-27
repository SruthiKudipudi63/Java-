import java.sql.*;

public class DBConnection {
    static final String URL = "jdbc:mysql://localhost:3306/electricity_bill";
    static final String USER = "root";   // change to your MySQL username
    static final String PASS = "1463"; // change to your MySQL password

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
