package ClassAssignments.Assignments_04;
interface Payment{
    void pay(double amount);
}
abstract class OnlinePayment implements Payment{
    void generateReceipt() {
        System.out.println("Receipt generated successfully");
    }
}
class CreditCardPayment extends OnlinePayment {
    @Override
    public void pay(double amount) {
        System.out.println("Payment of "+amount+" done using Credit card");
        generateReceipt();
    }
}
class UPIPayment extends OnlinePayment{
    @Override
    public void pay(double amount) {
        System.out.println("Payment of "+amount+" done using UPI");
        generateReceipt();
    }
}
public class BankPayment {
    public static void main(String[] args) {
        Payment creditCard = new CreditCardPayment();
        Payment upiPayment = new UPIPayment();
        upiPayment.pay(5000.00);
        creditCard.pay(4000.00);
    }
}
