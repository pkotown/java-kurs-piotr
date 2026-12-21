package pd02;

import java.util.Scanner;

public class BankApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount[] accounts = {new BankAccount("Anna", 1000),
                new BankAccount("Bartek", 250),
                new BankAccount("Celina", 0)};

        int option;
        do {
            printOptions();
            option = sc.nextInt();
            int accountNumber;
            switch (option) {
                case 1:
                    printAccounts(accounts);
                    break;
                case 2:
                    System.out.println("Podaj numer konta do zlecenia wpłaty: ");
                    accountNumber = sc.nextInt();
                    if (isValidAccount(accountNumber, accounts)) {
                        System.out.println("Podaj kwotę wpłaty: ");
                        double amount = sc.nextDouble();
                        boolean successDeposit = accounts[accountNumber].deposit(amount);
                        if (successDeposit) {
                            System.out.println("Pomyślnie wpłacono " + amount + " zł na konto " + accounts[accountNumber].getOwner());
                        } else {
                            System.out.println("Nie udało się wpłacić środków");
                        }
                    } else {
                        System.out.println("Nie ma takiego numeru konta!");
                    }
                    break;
                case 3:
                    System.out.println("Podaj numer konta do zlecenia wypłaty: ");
                    accountNumber = sc.nextInt();
                    if (isValidAccount(accountNumber, accounts)) {
                        System.out.println("Podaj kwotę wypłaty: ");
                        double amount = sc.nextDouble();
                        boolean successWithdraw = accounts[accountNumber].withdraw(amount);
                        if (successWithdraw) {
                            System.out.println("Pomyślnie wypłacono " + amount + " zł z konta " + accounts[accountNumber].getOwner());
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
                    if (isValidAccount(fromAccount, accounts)) {
                        System.out.println("Podaj numer konta odbiorcy przelewu: ");
                        int toAccount = sc.nextInt();
                        if (isValidAccount(toAccount, accounts)) {
                            System.out.println("Podaj kwotę przelewu: ");
                            double amount = sc.nextDouble();
                            boolean successTransfer = transfer(fromAccount, toAccount, amount, accounts);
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

    private static boolean isValidAccount(int accountNumber, BankAccount[] accounts) {
        return accountNumber <= accounts.length - 1 && accountNumber >= 0;
    }

    private static void printAccounts(BankAccount[] accounts) {
        for (int i = 0; i < accounts.length; i++) {
            System.out.println("Numer konta: " + i +
                    " | Właściciel: " + accounts[i].getOwner() +
                    " | Saldo: " + accounts[i].getBalance());
            System.out.println();
        }
    }

    private static boolean transfer(int fromAccount, int toAccount, double amount, BankAccount[] accounts) {
        boolean successWithdraw = accounts[fromAccount].withdraw(amount);
        if (successWithdraw) {
            accounts[toAccount].deposit(amount);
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

