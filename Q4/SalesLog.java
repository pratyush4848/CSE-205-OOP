package Q4;

import java.io.*;

public class SalesLog {
    public static void main(String[] args) {
        double[] sales = {1000, 1200, 900, 1500, 1300, 1100, 1400};

        try (BufferedWriter bw =
                     new BufferedWriter(new FileWriter("weekly_sales.txt"))) {

            for (double s : sales) {
                bw.write(String.valueOf(s));
                bw.newLine();
            }

            System.out.println("Sales saved.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}