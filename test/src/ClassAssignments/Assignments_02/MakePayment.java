package ClassAssignments.Assignments_02;

abstract class Payment{
    protected double balance;

    public Payment(double balance){
        this.balance = balance;
    }
    abstract void pay(double amount);

    void deposit(double amount){
        this.balance +=amount;
    }
    void withdraw(double amount){
        if(this.balance>=amount){
            System.out.println("Withdraw successful !");
            this.balance-=amount;
        }
        else System.out.println("Insufficient balance !");
    }
    void availableBalance(){
        System.out.println("Available balance is : "+this.balance);
    }
}
class CardPayment extends Payment{
    public CardPayment(double balance) {
        super(balance);
    }
    @Override
    void pay(double amount) {
        if(this.balance<amount) System.out.println("Insufficient balance !");
        else {
            System.out.println("Payment of "+amount+" done via Card");
            this.balance-=amount;
        }
    }
}
class CashPayment extends Payment{
    public CashPayment(double balance) {
        super(balance);
    }
    @Override
    void pay(double amount) {
        if(this.balance<amount) System.out.println("Insufficient balance !");
        else {
            System.out.println("Payment of "+amount+" done via Cash");
            this.balance-=amount;
        }
    }
}

public class MakePayment {
    public static void main(String[] args) {
        CardPayment debitCard = new CardPayment(5000.00);
        CashPayment cash = new CashPayment(1200.00);

        cash.availableBalance();
        debitCard.availableBalance();

        cash.deposit(200.00);
        debitCard.pay(500);
        cash.pay(3000);
    }
}
