package Q9;

import java.io.*;
import java.util.*;

public class LogReader {
    public static void main(String[] args) {

        ArrayList<String> errors = new ArrayList<>();

        try {
            Scanner sc = new Scanner(new File("server.log"));

            while (sc.hasNextLine()) {
                String line = sc.nextLine();

                if (line.contains("ERROR")) {
                    errors.add(line);
                }
            }

            sc.close();

            for (String s : errors)
                System.out.println(s);

        } catch (FileNotFoundException e) {
            System.out.println("Log file not found.");
        }
    }
}
