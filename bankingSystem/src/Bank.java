import java.util.*;

class Bank {
    private ArrayList<Account> accounts = new ArrayList<>();

    public void addAccount(Account account) {
        accounts.add(account);
        System.out.println("Account added successfully!");
    }

    public Account findAccount(String accountNumber) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) {
                return acc;
            }
        }
        return null; // Account not found
    }

    public void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found!");
            return;
        }

        for (Account acc : accounts) {
            System.out.println(acc); // Uses toString() method
        }
    }

    public void calculateInterestForAll() {
        for (Account acc : accounts) {
            acc.calculateInterest(); // Polymorphism in action!
        }
    }


}