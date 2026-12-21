package pd02;

public class BankAccount {
    private String owner;
    private double balance;

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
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
        } else {
            balance -= amount;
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
