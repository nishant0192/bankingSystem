import java.util.Scanner;

public class Main {
    private static Bank bank = new Bank();
    private static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args){
        while(true){
            showMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice){
                case 1: createSavingsAccount(); break;
                case 2: createCurrentAccount(); break;
                case 3: depositMoney(); break;
                case 4: withdrawMoney(); break;
                case 5: checkBalance(); break;
                case 6: bank.calculateInterestForAll(); break;
                case 7: bank.displayAllAccounts(); break;
                case 8 : System.exit(0); break;
            }
        }
    }
    private static void showMenu() {
        System.out.println("\n=== Banking System Menu ===");
        System.out.println("1. Create Savings Account");
        System.out.println("2. Create Current Account");
        System.out.println("3. Deposit Money");
        System.out.println("4. Withdraw Money");
        System.out.println("5. Check Balance");
        System.out.println("6. Calculate Interest for All Accounts");
        System.out.println("7. Display All Accounts");
        System.out.println("8. Exit");
        System.out.print("Enter your choice: ");
    }
    private static void createSavingsAccount() {
        System.out.println("\n=== Create Savings Account ===");
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine();

        System.out.print("Enter Account Holder Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Initial Deposit: ");
        double balance = scanner.nextDouble();

        System.out.print("Enter Interest Rate: ");
        double rate = scanner.nextDouble();

        SavingsAccount savingsAcc = new SavingsAccount(accNum, name, balance, rate);
        bank.addAccount(savingsAcc);

        System.out.println("Savings Account created successfully!");
    }

    private static void createCurrentAccount() {
        System.out.println("\n=== Create Current Account ===");
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine();

        System.out.print("Enter Account Holder Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Initial Deposit: ");
        double balance = scanner.nextDouble();

        System.out.print("Enter OverdraftLimit: ");
        double limit = scanner.nextDouble();

        CurrentAccount currentAcc = new CurrentAccount(accNum, name, balance, limit);
        bank.addAccount(currentAcc);

        System.out.println("Current Account created successfully!");
    }

    private static void depositMoney() {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine();

        Account account = bank.findAccount(accNum);
        if (account == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.print("Enter deposit amount: ");
        double amount = scanner.nextDouble();

        account.deposit(amount);
    }

    private static void withdrawMoney() {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine();

        Account account = bank.findAccount(accNum);
        if (account == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.print("Enter withdrawal amount: ");
        double amount = scanner.nextDouble();

        account.withdraw(amount);
    }

    private static void checkBalance() {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine();

        Account account = bank.findAccount(accNum);
        if (account == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.println("Current Balance: $" + account.getBalance());
    }
}