public class banksystem {
    public static void main(String[] args) {
        Bankaccount savingsAccount = new SavingAccount("SA123", 1000.0, 0.02);
        Bankaccount checkingAccount = new CheckingAccount("CA456", 1500.0, .0);
        savingsAccount.deposit(500.0);

        savingsAccount.displayBalance();
        savingsAccount.withdraw(2000.0);
        savingsAccount.displayBalance();
        checkingAccount.deposit(300.0);
        checkingAccount.displayBalance();
        checkingAccount.withdraw(2500.0);
        checkingAccount.displayBalance();
    }
}