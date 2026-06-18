package Q11;
import java.util.ArrayList;

class Fleet {
    public static void main(String[] args) {

        ArrayList<Vehicle> fleet = new ArrayList<>();

        fleet.add(new Bike());
        fleet.add(new Bus());

        for (Vehicle v : fleet) {
            System.out.println("Fee: " + v.calculateFee());
        }
    }
}