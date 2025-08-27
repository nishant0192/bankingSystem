public class SavingsAccount extends Account{
    private final double interestRate;
    private static final double MIN_BAL = 500.00;
    public SavingsAccount(String accNum, String name, double balance, double interestRate){
        super(accNum, name, balance);
        this.interestRate = interestRate;
    }
    @Override
    public void calculateInterest(){
        balance += (balance * interestRate) / 100;
        System.out.println("Current balance " + balance);
    }

    @Override
    public boolean withdraw(double amount){
        if(balance - amount >= MIN_BAL){
            super.withdraw(amount);
            return true;
        }
        else return false;
    }
}
