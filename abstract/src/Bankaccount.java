abstract public class Bankaccount {
    protected String accountnumber;
    protected double balance;

    public Bankaccount(String accountnumber, double balance) {
        this.accountnumber = accountnumber;
        this.balance = balance;
    }

    public abstract void deposit(double amount);

    public abstract void withdraw(double amount);

    public void displayBalance() {
        System.out.println("Account Number :" + accountnumber);
        System.out.println("Balance:$" + balance);
    }
}
class CheckingAccount extends Bankaccount {
    private double overdraftLimit;
    public CheckingAccount(String accountNumber, double balance, double
            overdraftLimit) {
        super(accountNumber, balance);
        this.overdraftLimit = overdraftLimit;
    }
    @Override
    public void deposit(double amount) {
        balance += amount;
    }
    @Override
    public void withdraw(double amount) {
        if (balance + overdraftLimit >= amount) {
            balance -= amount;
        } else {
            System.out.println("Insufficient funds.");
        }
    }
}