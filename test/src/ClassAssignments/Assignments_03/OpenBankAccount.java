package ClassAssignments.Assignments_03;

class Account{
    private static final String bankName = "State Bank of India";
    private static double interestRate = 1.57;
    private static int generateAccountNum = 220100167;
    private int accountNumber;
    private String username;
    private double balance;

    Account(){}

    public Account( String username, double balance) {
        this.accountNumber = Account.getGenerateAccountNum();
        this.username = username;
        this.balance = balance;
    }

    private static int getGenerateAccountNum(){
        return Account.generateAccountNum++;
    }

    @Override
    public String toString() {
        return "Bank Name: "+Account.bankName+"\n"+
                "Name:" + username +"\n"+
                "accountNumber: " + accountNumber +"\n"+
                "balance: " + balance +"\n"+
                "Interest Rate: "+Account.interestRate+"\n";
    }
}

class SavingAccount extends Account{
    private static final String accountType = "SAVINGS";

    public SavingAccount(String username, String password, double balance) {
        super(username, balance);
    }
    void showDetails(){
        System.out.println(super.toString()+"Account Type: "+SavingAccount.accountType);
    }
}
class CurrentAccount extends Account{
    private static final String accountType = "CURRENT";

    public CurrentAccount(String username, String password, double balance) {
        super(username, balance);
    }
    void showDetails(){
        System.out.println(super.toString()+"Account Type: "+CurrentAccount.accountType);
    }
}
public class OpenBankAccount {
    public static void main(String[] args) {
        SavingAccount saving = new SavingAccount("John Deo","John@123",5000.00);
        CurrentAccount current = new CurrentAccount("Paul Deo","Paul@123",9000.00);
        current.showDetails();
        System.out.println();
        saving.showDetails();
    }
}
