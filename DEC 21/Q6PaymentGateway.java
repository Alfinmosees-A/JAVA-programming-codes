abstract class Payment {
    final String transactionId;
    double amount;
    Payment(String transactionId, double amount) { this.transactionId = transactionId; this.amount = amount; }
    boolean validate() {
        boolean valid = amount > 0 && transactionId != null && !transactionId.isEmpty();
        System.out.println("Transaction " + transactionId + " validation: " + valid); return valid;
    }
    abstract void processPayment();
}
class CreditCardPayment extends Payment {
    CreditCardPayment(String id, double amount) { super(id, amount); }
    void processPayment() { if (validate()) System.out.println("Credit card payment processed: " + amount); }
}
class UpiPayment extends Payment {
    UpiPayment(String id, double amount) { super(id, amount); }
    void processPayment() { if (validate()) System.out.println("UPI payment processed: " + amount); }
}
class NetBankingPayment extends Payment {
    NetBankingPayment(String id, double amount) { super(id, amount); }
    void processPayment() { if (validate()) System.out.println("Net banking payment processed: " + amount); }
}
public class Q6PaymentGateway {
    public static void main(String[] args) {
        Payment[] payments = { new CreditCardPayment("TXN-1", 1500), new UpiPayment("TXN-2", 800), new NetBankingPayment("TXN-3", 2200) };
        for (Payment payment : payments) payment.processPayment();
    }
}
