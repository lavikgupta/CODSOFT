import java.util.*;

public class AtmMachine {
    public static double balance = 1000;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to our Bank");
        while (true) {
            System.out.println("1-Check Balance");
            System.out.println("2-Withdrawing");
            System.out.println("3-Depositing");
            System.out.print("Choose the options:");
            int options = sc.nextInt();

            switch (options) {
                case 1:
                    System.out.println("Your current balance : " + balance);
                    break;
                case 2:
                    System.out.print("enter the withdraw amount :");
                    double withdraw = sc.nextDouble();
                    if (withdraw > 0 && withdraw < balance) {
                        balance -= withdraw;
                    } else {
                        System.out.println("Insufficient balance:");
                    }
                    break;
                case 3:
                    System.out.print("enter the deposite amount :");
                    double deposite = sc.nextDouble();
                    if (deposite > 0) {
                        balance += deposite;
                    } else {
                        System.out.println("Invalid deposite amount :");
                    }
                    break;
                case 4:
                    System.out.println("Thank You For Using This Atm Machine : Good bye ");

                    sc.close();
                    return;

                default:
                    System.out.println("invalid options:");
                    break;
            }

        }
    }
}