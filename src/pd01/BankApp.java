package pd01;

import java.util.Scanner;

public class BankApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] owners = {"Anna", "Bartek", "Celina"};
        double[] balances = {1000, 250, 0};
        int option;
        do {
            printOptions();
            option = sc.nextInt();
            int accountNumber;
            switch (option) {
                case 1:
                    printAccounts(owners, balances);
                    break;
                case 2:
                    System.out.println("Podaj numer konta do zlecenia wpłaty: ");
                    accountNumber = sc.nextInt();
                    if (isValidAccount(accountNumber, balances)) {
                        System.out.println("Podaj kwotę wpłaty: ");
                        double amount = sc.nextDouble();
                        deposit(accountNumber, balances, amount);
                    } else {
                        System.out.println("Nie ma takiego numeru konta!");
                    }
                    break;
                case 3:
                    System.out.println("Podaj numer konta do zlecenia wypłaty: ");
                    accountNumber = sc.nextInt();
                    if (isValidAccount(accountNumber, balances)) {
                        System.out.println("Podaj kwotę wypłaty: ");
                        double amount = sc.nextDouble();
                        boolean successWithdraw = withdraw(accountNumber, balances, amount);
                        if (successWithdraw) {
                            System.out.println("Środki zostały wypłacone");
                        } else {
                            System.out.println("Nie udało się wypłacić środków");
                        }
                    } else {
                        System.out.println("Nie ma takiego numeru konta!");
                    }
                    break;
                case 4:
                    System.out.println("Podaj numer konta nadawcy przelewu: ");
                    int fromAccount = sc.nextInt();
                    if (isValidAccount(fromAccount, balances)) {
                        System.out.println("Podaj numer konta odbiorcy przelewu: ");
                        int toAccount = sc.nextInt();
                        if (isValidAccount(toAccount, balances)) {
                            System.out.println("Podaj kwotę przelewu: ");
                            double amount = sc.nextDouble();
                            boolean successTransfer = transfer(fromAccount, toAccount, amount, balances);
                            if (successTransfer) {
                                System.out.println("Przelew został wykonany pomyślnie!");
                            } else {
                                System.out.println("Przelew nie został wykonany!");
                            }
                        } else {
                            System.out.println("Nie ma takiego numeru konta odbiorcy!");
                        }
                    } else {
                        System.out.println("Nie ma takiego numeru konta nadawcy!");
                    }
                    break;
                case 0:
                    System.out.println("Do widzenia!");
                    sc.close();
                    break;
                default:
                    System.out.println("Dane zostały wprowadzone niepoprawnie!");
            }
        } while (option != 0);
    }

    private static boolean isValidAccount(int accountNumber, double[] balances) {
        return accountNumber <= balances.length - 1 && accountNumber >= 0;
    }

    private static void printAccounts(String[] owners, double[] balances) {
        for (int i = 0; i < owners.length; i++) {
            System.out.println("Numer konta: " + i +
                    " | Właściciel: " + owners[i] +
                    " | Saldo: " + balances[i]);
            System.out.println();
        }
    }

    private static void deposit(int accountNumber, double[] balances, double amount) {
        if (amount > 0) {
            balances[accountNumber] += amount;
        } else {
            System.out.println("Kwota musi być większa od 0!");
        }
    }

    private static boolean withdraw(int accountNumber, double[] balances, double amount) {
        if (amount > 0 && balances[accountNumber] >= amount) {
            balances[accountNumber] -= amount;
            return true;
        } else if (amount <= 0) {
            System.out.println("Kwota musi być większa od 0!");
            return false;
        } else if (amount > balances[accountNumber]) {
            System.out.println("Brak wystarczającej ilości środków na koncie!");
            return false;
        } else {
            return false;
        }
    }

    private static boolean transfer(int fromAccount, int toAccount, double amount, double[] balances) {
        boolean successWithdraw = withdraw(fromAccount, balances, amount);
        if (successWithdraw) {
            deposit(toAccount, balances, amount);
            return true;
        } else {
            return false;
        }
    }

    private static void printOptions() {
        System.out.println("Lista kont - 1");
        System.out.println("Wpłata - 2");
        System.out.println("Wypłata - 3");
        System.out.println("Przelew - 4");
        System.out.println("Koniec programu - 0");
    }

}


