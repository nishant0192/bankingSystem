public interface BankingOperations {
    void deposit(double amount);
    boolean withdraw(double amount);
    double getBalance();
    void printStatement();
}
