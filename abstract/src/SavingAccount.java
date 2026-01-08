class SavingAccount extends Bankaccount {
    private double interestRate;
    public SavingAccount(String accountnumber, double balance,double interestRate){
    super(accountnumber,balance);
this.interestRate=interestRate;
}
@Override
public void deposit(double amount) {
    balance += amount;
}
@Override
public void withdraw(double amount) {
    if (balance >= amount) {
        balance -= amount;
    } else {
        System.out.println("Insufficient funds");
    }
}
}