abstract class BankAccount {
    final int accountNumber;
    double balance;
    static final double MINIMUM_BALANCE = 1000;
    BankAccount(int accountNumber, double balance) { this.accountNumber = accountNumber; this.balance = balance; }
    void deposit(double amount) { if (amount > 0) balance += amount; }
    abstract void withdraw(double amount);
    void displayBalance() { System.out.println("Account: " + accountNumber + ", Balance: " + balance); }
}
class SavingsAccount extends BankAccount {
    SavingsAccount(int number, double balance) { super(number, balance); }
    void withdraw(double amount) {
        if (amount > 0 && balance - amount >= MINIMUM_BALANCE) balance -= amount;
        else System.out.println("Withdrawal denied: minimum balance required.");
    }
}
class CurrentAccount extends BankAccount {
    CurrentAccount(int number, double balance) { super(number, balance); }
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) balance -= amount;
        else System.out.println("Withdrawal denied: insufficient balance.");
    }
}
public class Q2SecureBanking {
    public static void main(String[] args) {
        BankAccount savings = new SavingsAccount(201, 5000);
        BankAccount current = new CurrentAccount(202, 5000);
        savings.deposit(500); savings.withdraw(2000); savings.displayBalance();
        current.deposit(500); current.withdraw(5200); current.displayBalance();
    }
}
