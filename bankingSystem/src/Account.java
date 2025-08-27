public abstract class Account implements BankingOperations{
    protected String accountNumber;
    protected String holderName;
    protected double balance;

    protected Account(String accountNumber, String holderName, double balance){
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    @Override
    public void deposit(double amount){
        if(amount <= 0) {
            System.out.println("Invalid amount! Please enter positive value.");
            return;
        }
        this.balance += amount;
        System.out.println("Deposited successfully! Current balance: " + balance);
    }

    @Override
    public boolean withdraw(double amount){
        if(balance - amount >= 0){
            this.balance -= amount;
            System.out.println("Withdrawal successful! Current balance: " + balance);
            return true;
        } else {
            System.out.println("Insufficient funds!");
            return false;
        }
    }

    @Override
    public double getBalance(){
        return balance;
    }

    @Override
    public void printStatement() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    @Override
    public String toString() {
        return String.format("Account: %s | Holder: %s | Balance: $%.2f",
                accountNumber, holderName, balance);
    }

    public abstract void calculateInterest();
}
