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
            switch (option) {
                case 1:
                    printAccounts(owners, balances);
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

    private static void printAccounts(String[] owners, double[] balances) {
        for (int i = 0; i < owners.length; i++) {
            System.out.println("Numer konta: " + i +
                    " | Właściciel: " + owners[i] +
                    " | Saldo: " + balances[i]);
            System.out.println();
        }
    }

    private static void deposit() {

    }

    private static boolean withdraw() {
        return true;
    }

    private static void transfer() {

    }

    private static void printOptions() {
        System.out.println("Lista kont - 1");
        System.out.println("Wpłata - 2");
        System.out.println("Wypłata - 3");
        System.out.println("Przelew - 4");
        System.out.println("Koniec programu - 0");
    }

}


