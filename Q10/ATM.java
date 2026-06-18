package Q10;

public class ATM {
    public static void main(String[] args) {

        BankAccount acc = new BankAccount(1000);

        acc.withdraw(300);

        System.out.println("Balance: " + acc.getBalance());
    }
}