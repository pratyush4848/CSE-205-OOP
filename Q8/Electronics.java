package Q8;

class Electronics implements Discountable {

    String name;
    double price;

    Electronics(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public void applyDiscount(double pct) {
        price = price - (price * pct / 100);
    }

    void display() {
        System.out.println(name + " : $" + price);
    }
}