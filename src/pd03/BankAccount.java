package pd03;

public class BankAccount {
    private String owner;
    private double balance;
    private int successfulOperations;
    private int number;

    private static final int START_NUMBER = 1000;
    private static int accountCounter = START_NUMBER;


    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
        accountCounter++;
        this.number = accountCounter;
    }

    public BankAccount(String owner) {
        this(owner, 0);
    }

    public static int getAccountsCount() {
        return accountCounter - START_NUMBER;
    }

    public int getNumber() {
        return number;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public int getSuccessfulOperations() {
        return successfulOperations;
    }

    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            successfulOperations++;
            return true;
        } else {
            System.out.println("Kwota musi być większa od 0!");
            return false;
        }
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Kwota musi być większa od 0!");
            return false;
        } else if (amount > balance) {
            System.out.println("Brak wystarczającej ilości środków na koncie!");
            return false;
        } else if (amount > 2000) {
            System.out.println("Jednorazowo można wypłacić max. 2000 zł!");
            return false;
        } else {
            balance -= amount;
            successfulOperations++;
            return true;
        }
    }

    public boolean transfer(double amount, BankAccount receiver) {
        boolean successWithdraw = this.withdraw(amount);
        if (successWithdraw) {
            receiver.deposit(amount);
            return true;
        } else {
            return false;
        }
    }
}
