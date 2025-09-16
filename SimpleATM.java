
import java.util.Scanner;

class Account {
    private double funds;
    public Account(double initialFunds) {
        this.funds = initialFunds;
    }
    public void addMoney(double value) {
        if (value > 0) {
            funds += value;
            System.out.println("Deposited: " + value);
        } else {
            System.out.println("Cannot deposit a negative amount.");
        }
    }
    public void subtractMoney(double value) {
        if (value > 0 && value <= funds) {
            funds -= value;
            System.out.println("Withdrawn: " + value);
        } else if (value > funds) {
            System.out.println("Balance not sufficient.");
        } else {
            System.out.println("Cannot withdraw a negative amount.");
        }
    }
    public void showFunds() {
        System.out.println("Balance Available: " + funds);
    }
}

public class SimpleATM {
    private Account personAccount;
    private Scanner input;

    public SimpleATM(Account acc) {
        this.personAccount = acc;
        input = new Scanner(System.in);
    }

    public void runATM() {
        boolean running = true;
        while (running) {
            System.out.println("\n--- ATM Options ---");
            System.out.println("1) View Balance");
            System.out.println("2) Deposit Funds");
            System.out.println("3) Withdraw Funds");
            System.out.println("4) Quit ATM");
            System.out.print("Select an action: ");

            int selection = input.nextInt();

            switch (selection) {
                case 1:
                    personAccount.showFunds();
                    break;
                case 2:
                    System.out.print("Deposit amount: ");
                    double addVal = input.nextDouble();
                    personAccount.addMoney(addVal);
                    break;
                case 3:
                    System.out.print("Withdraw amount: ");
                    double subVal = input.nextDouble();
                    personAccount.subtractMoney(subVal);
                    break;
                case 4:
                    System.out.println("Session ended. Take care!");
                    running = false;
                    break;
                default:
                    System.out.println("Option not recognized.");
            }
        }
        input.close();
    }

    public static void main(String[] args) {
        Account acc = new Account(1000.0);
        SimpleATM atmApp = new SimpleATM(acc);
        atmApp.runATM();
    }
}

