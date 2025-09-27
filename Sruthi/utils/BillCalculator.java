package utils;

public class BillCalculator {
    public static double calculateBill(int units) {
        double amount = 0;
        if (units <= 100) {
            amount = units * 1.20;
        } else if (units <= 300) {
            amount = 100 * 1.20 + (units - 100) * 2.00;
        } else {
            amount = 100 * 1.20 + 200 * 2.00 + (units - 300) * 3.00;
        }
        return amount;
    }
}
