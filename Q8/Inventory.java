package Q8;

public class Inventory {
    public static void main(String[] args) {

        Electronics[] inventory = {
                new Electronics("Laptop", 1000),
                new Electronics("Phone", 500)
        };

        for (Electronics e : inventory) {
            e.applyDiscount(10);
            e.display();
        }
    }
}