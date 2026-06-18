package Q6;

import java.util.ArrayList;

public class DuplicateFinder {
    public static void main(String[] args) {

        ArrayList<String> guests = new ArrayList<>();

        guests.add("Pratyush");
        guests.add("Saheel");
        guests.add("Pratyush");
        guests.add("Dev");
        guests.add("Saheel");

        for (int i = 0; i < guests.size(); i++) {
            for (int j = i + 1; j < guests.size(); j++) {
                if (guests.get(i).equals(guests.get(j))) {
                    System.out.println("Duplicate: " + guests.get(i));
                }
            }
        }
    }
}