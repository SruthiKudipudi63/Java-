package utils;
import java.io.*;

public class ExportUtils {
    public static void exportToFile(String data) {
        try (FileWriter fw = new FileWriter("bills_report.txt")) {
            fw.write(data);
            System.out.println("Report exported to bills_report.txt");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
