import java.io.IOException;

class BankAccount
{
    int accountNumber=101;
    double balance=10000;

    protected double withdraw(double amount) throws IOException
    {
        if (amount>0 && amount<=balance)
            balance=balance-amount;
        else
            System.out.println("Withdrawal rejected");
        return balance;
    }
}
class SavingsAccount extends BankAccount
{
    public double withdraw(double amount)
    {
        if (amount>0 && balance-amount>=5000)
            balance=balance-amount;
        else
            System.out.println("Minimum balance must be 5000");
        return balance;
    }
}
class CurrentAccount extends BankAccount
{
    public double withdraw(double amount)
    {
        if (amount>0 && balance-amount>=-50000)
            balance=balance-amount;
        else
            System.out.println("Withdrawal rejected");
        return balance;
    }
}
class SeniorCitizenAccount extends BankAccount
{

    public double withdraw(double amount)
    {
        if (amount>0 && balance-amount>=-2000)
            balance=balance-amount;
        else
            System.out.println("Withdrawal rejected");
        return balance;
    }


    public double withdraw(int amount)
    {
        System.out.println("int overload");
        return withdraw((double)amount);
    }
}

class BankingApplication
{
    public static void main(String[]args) throws IOException
    {
        BankAccount obj= new SavingsAccount();
        System.out.println("Savings balance: "+obj.withdraw(12000.0));

        obj= new CurrentAccount();
        System.out.println("Current balance: "+obj.withdraw(12000.0));

        obj= new SeniorCitizenAccount();
        System.out.println("Senior citizen balance: "+obj.withdraw(12000.0));

        SeniorCitizenAccount s= new SeniorCitizenAccount();
        System.out.println("Balance: "+s.withdraw(1000));
    }
}
