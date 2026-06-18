package Q15;

class Contractor extends Employee {

    int hours;
    double rate;

    Contractor(String name, int hours, double rate) {
        super(name);
        this.hours = hours;
        this.rate = rate;
    }

    double calculatePay() {
        return hours * rate;
    }
}
