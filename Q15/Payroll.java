package Q15;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Payroll {
    public static void main(String[] args) {
        ArrayList<Employee> staff = new ArrayList<>();

        staff.add(new FullTime("Pratyush", 3000));
        staff.add(new Contractor("Diwash", 80, 25));

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("payroll_report.txt"))) {
            for (Employee e : staff) {
                String record = e.name + " : $" + e.calculatePay();
                bw.write(record);
                bw.newLine();
                System.out.println(record);
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}