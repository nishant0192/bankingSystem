public class CurrentAccount extends Account{
    private final double overdraftLimit;

    public CurrentAccount(String accNum, String name, double balance, double overdraftLimit){
        super(accNum, name, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void calculateInterest(){
        System.out.println("Current accounts don't earn Interest");
    }
    @Override
    public boolean withdraw(double amount){
        if(balance - amount >= -overdraftLimit){
            super.withdraw(amount);
            return true;
        }
        else return false;
    }
}
