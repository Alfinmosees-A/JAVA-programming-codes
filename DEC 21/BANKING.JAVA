abstract class BankAccount {
    final int accountNumber;
    double balance;
    static final int MINIMUM_BALANCE = 1000;
    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    void deposit(int amount) {
        balance += amount;
    }
    abstract void withdraw(int amount);
    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}
class SavingsAccount extends BankAccount {
    SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }
    void withdraw(int amount) {
        if (balance - amount >= MINIMUM_BALANCE) {
            balance -= amount;
        } else {
            System.out.println("Minimum balance must be maintained.");
        }
    }
}
class CurrentAccount extends BankAccount {
    CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }
    void withdraw(int amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Insufficient balance.");
        }
    }
}
public class Banking {
    public static void main(String[] args) {
        BankAccount savings = new SavingsAccount(101, 5000);
        BankAccount current = new CurrentAccount(102, 5000);
        savings.deposit(1000);
        savings.withdraw(2000);
        savings.displayBalance();
        current.deposit(1000);
        current.withdraw(5500);
        current.displayBalance();
    }
}