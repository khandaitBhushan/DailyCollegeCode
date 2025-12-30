package ClassAssignments.Assignments_02;

public class BankAccount {
    private double balance;
    private String name;
    private int accountNumber;

    public BankAccount() {
    }

    public BankAccount(double balance, String name, int accountNumber) {
        this.balance = balance;
        this.name = name;
        this.accountNumber = accountNumber;
    }

    public void getBalance() {
        System.out.println("Your current balance : "+this.balance);
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    @Override
    public String toString() {
        return "BankAccount{" +
                "balance=" + balance +
                ", name='" + name + '\'' +
                ", accountNumber=" + accountNumber +
                '}';
    }

    public void deposit(double balance){
        this.balance += balance;
        System.out.println("Your current balance : "+this.balance);
    }

    public void withdraw(double balance){
        if(balance<=this.balance) {
            this.balance -=balance;
            System.out.println("Withdraw successfully : "+balance);
            System.out.println("Your current balance : " + this.balance);
        }
    }

    public static void main(String[] args) {
        BankAccount account1 = new BankAccount(5000.00,"John Deo",220100167);
        BankAccount account2 = new BankAccount(10000.00,"Paul Deo",220100168);

        account2.getBalance();
        account2.deposit(500);
        account2.withdraw(300);

    }

}
