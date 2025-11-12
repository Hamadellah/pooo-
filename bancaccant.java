public class bancaccant {
    private String accountNumber;
    private double balance;

    public bancaccant(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Invalid or insufficient funds for withdrawal.");
        }
    }

    public void displayBalance() {

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: " + balance);
    }
        public static void main(String[] args) {
            bancaccant myAccount = new bancaccant("123456789", 500.0);
            myAccount.displayBalance();
            myAccount.deposit(200.0);
            myAccount.withdraw(100.0);
            myAccount.displayBalance();
        }
    }


